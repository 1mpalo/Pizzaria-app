package com.example.pizzeriaapp.data.repository

import android.app.PendingIntent
import com.example.pizzeriaapp.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthEmailException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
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
}