package com.myfamily.app.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TaskDto(
    val id: String,
    val title: String,
    val description: String = "",
    val completed: Boolean = false,
    @SerialName("created_at") val createdAt: Long = 0L
)

@Serializable
data class CreateTaskRequestDto(
    val title: String,
    val description: String = ""
)
