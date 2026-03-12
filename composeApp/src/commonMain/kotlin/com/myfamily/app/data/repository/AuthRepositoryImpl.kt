package com.myfamily.app.data.repository

import com.myfamily.app.data.remote.ApiService
import com.myfamily.app.domain.model.Task
import com.myfamily.app.domain.model.User
import com.myfamily.app.domain.repository.AuthRepository

class AuthRepositoryImpl(
    private val apiService: ApiService
) : AuthRepository {

    private var currentUser: User? = null

    override suspend fun login(email: String, password: String): Result<User> {
        return runCatching {
            val response = apiService.login(email, password)
            val user = User(
                id = response.user.id,
                email = response.user.email,
                displayName = response.user.displayName,
                token = response.token
            )
            currentUser = user
            user
        }
    }

    override fun logout() {
        currentUser = null
    }

    override fun getCurrentUser(): User? = currentUser

    override fun isLoggedIn(): Boolean = currentUser != null
}
