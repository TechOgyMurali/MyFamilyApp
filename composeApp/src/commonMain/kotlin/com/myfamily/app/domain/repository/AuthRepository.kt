package com.myfamily.app.domain.repository

import com.myfamily.app.domain.model.User

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<User>
    fun logout()
    fun getCurrentUser(): User?
    fun isLoggedIn(): Boolean
}
