package com.example.pizzeriaapp.data.repository

import android.app.Activity
import android.app.PendingIntent
import android.util.Log
import com.example.pizzeriaapp.domain.repository.AuthRepository
import com.google.firebase.FirebaseException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthEmailException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class AuthRepositoryImplementation(
    private val firebaseAuth: FirebaseAuth
) : AuthRepository {

    override suspend fun register(
        username: String,
        email: String,
        password: String
    ): Result<Boolean> {
        try {
            val result = suspendCoroutine { continuation ->
                firebaseAuth.createUserWithEmailAndPassword(email,password)
                    .addOnSuccessListener {
                        CoroutineScope(Dispatchers.IO).launch {
                            continuation.resume(login(email, password))
                        }
                    }
                    .addOnFailureListener { exception ->
                        continuation.resumeWithException(exception)
                    }
            }

            return result

        } catch (e: FirebaseAuthInvalidCredentialsException) {
            return Result.failure(e)
        } catch (e: FirebaseAuthUserCollisionException) {
            return Result.failure(e)
        } catch (e: Exception) {
            if(e is PendingIntent.CanceledException) throw e
            return Result.failure(e)
        }
    }

    override suspend fun login(email: String, password: String): Result<Boolean> {
        try {
            val result = suspendCoroutine { continuation ->
                firebaseAuth.signInWithEmailAndPassword(email, password)
                    .addOnSuccessListener {
                        continuation.resume(Result.success(true))
                    }
                    .addOnFailureListener { exception ->
                        continuation.resumeWithException(exception)
                    }
            }

            return result

        } catch (e: FirebaseAuthInvalidUserException) {
            return Result.failure(e)
        } catch (e: FirebaseAuthInvalidCredentialsException) {
            return Result.failure(e)
        } catch (e: Exception) {
            if(e is PendingIntent.CanceledException) throw e
            return Result.failure(e)
        }
    }

    override fun isLoggedIn(): Boolean {
        return firebaseAuth.currentUser != null
    }

    override fun logOut() {
        firebaseAuth.signOut()
    }

    override fun getUsersUid() : String {
        return firebaseAuth.currentUser?.uid
            ?: throw IllegalStateException("User is not authenticated")
    }

    override suspend fun sendVerificationCode(
        phoneNumber: String,
        activity: Activity,
        onCodeSent: (verificationId: String) -> Unit,
        onVerificationCompleted: (String) -> Unit,
        onError: (String) -> Unit
    ) {

        val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

            override fun onVerificationFailed(e: FirebaseException) {
                Log.d("defaultable tag","${e.message}")
                onError(e.localizedMessage ?: "Ошибка отправки кода")
            }

            override fun onCodeSent(
                verificationId: String,
                token: PhoneAuthProvider.ForceResendingToken
            ) {
                onCodeSent(verificationId)
            }

            override fun onVerificationCompleted(credential: PhoneAuthCredential) {
                val smsCode = credential.smsCode
                if(smsCode != null) {
                    onVerificationCompleted(smsCode)
                }
            }
        }


        val options = PhoneAuthOptions.newBuilder(firebaseAuth)
            .setPhoneNumber(phoneNumber)
            .setTimeout(60L, TimeUnit.SECONDS)
            .setActivity(activity)
            .setCallbacks(callbacks)
            .build()

        PhoneAuthProvider.verifyPhoneNumber(options)
    }

    override fun verifyCode(
        verificationId: String,
        code: String,
        onSuccess: (FirebaseUser) -> Unit,
        onError: (String) -> Unit
    ) {
        val credential = PhoneAuthProvider.getCredential(verificationId, code)
        firebaseAuth.signInWithCredential(credential)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    onSuccess(task.result?.user!!)
                } else {
                    onError(task.exception?.localizedMessage ?: "Неправильный код")
                }
            }
    }
}