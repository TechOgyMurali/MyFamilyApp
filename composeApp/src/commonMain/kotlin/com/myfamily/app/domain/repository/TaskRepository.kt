package com.myfamily.app.domain.repository

import com.myfamily.app.domain.model.Task

interface TaskRepository {
    suspend fun getTasks(): Result<List<Task>>
    suspend fun createTask(title: String, description: String): Result<Task>
    suspend fun getTaskById(id: String): Result<Task?>
}
