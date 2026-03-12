package com.myfamily.app.domain.model

data class User(
    val id: String,
    val email: String,
    val displayName: String? = null,
    val token: String
)
