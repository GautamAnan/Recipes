package com.gautam.recipes.domain.repository

import com.facebook.AccessToken
import com.gautam.recipes.domain.model.User
import com.gautam.recipes.util.Resource
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: FirebaseUser?

    fun isUserAuthenticated(): Boolean
    suspend fun signInWithEmail(email: String, password: String): Resource<User>
    suspend fun signUpWithEmail(email: String, password: String, displayName: String): Resource<User>
    suspend fun signInWithGoogle(account: GoogleSignInAccount): Resource<User>
    suspend fun signInWithFacebook(token: AccessToken): Resource<User>
    suspend fun signOut()
    suspend fun sendPasswordResetEmail(email: String): Resource<Unit>
    fun getAuthStateFlow(): Flow<Boolean>
    fun getCurrentUser(): User?
}

