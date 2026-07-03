package com.example.pizzeriaapp.data.repository

import android.app.PendingIntent
import com.example.pizzeriaapp.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

class AuthRepositoryImplementation(
    private val firebaseAuth: FirebaseAuth
) : AuthRepository {

    override suspend fun register(
        username: String,
        email: String,
        password: String
    ): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            firebaseAuth.createUserWithEmailAndPassword(email, password).await()

            Result.success(true)

        } catch (e: FirebaseAuthInvalidCredentialsException) {
            Result.failure(e)
        } catch (e: FirebaseAuthUserCollisionException) {
            Result.failure(e)
        } catch (e: Exception) {
            if(e is PendingIntent.CanceledException) throw e
            Result.failure(e)
        }
    }

    override suspend fun login(email: String, password: String): Result<Boolean> = withContext(Dispatchers.IO) {
        try {
            firebaseAuth.signInWithEmailAndPassword(email, password).await()

            Result.success(true)

        } catch (e: FirebaseAuthInvalidUserException) {
            Result.failure(e)
        } catch (e: FirebaseAuthInvalidCredentialsException) {
            Result.failure(e)
        } catch (e: Exception) {
            if(e is PendingIntent.CanceledException) throw e
            Result.failure(e)
        }
    }


    override fun isLoggedIn(): Boolean = firebaseAuth.currentUser != null

    override fun logOut() = firebaseAuth.signOut()

    override fun getUsersUid() : String = firebaseAuth.currentUser?.uid
            ?: throw IllegalStateException("User is not authenticated")

}