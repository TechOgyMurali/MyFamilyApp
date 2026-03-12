package com.myfamily.app.domain.model

data class Task(
    val id: String,
    val title: String,
    val description: String = "",
    val completed: Boolean = false,
    val createdAt: Long = 0L
)
