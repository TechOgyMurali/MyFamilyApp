package com.myfamily.app.data.repository

import com.myfamily.app.data.remote.ApiService
import com.myfamily.app.domain.model.Task
import com.myfamily.app.domain.repository.TaskRepository

class TaskRepositoryImpl(
    private val apiService: ApiService,
    private val getToken: () -> String?
) : TaskRepository {

    override suspend fun getTasks(): Result<List<Task>> {
        return runCatching {
            val token = getToken() ?: throw IllegalStateException("Not authenticated")
            apiService.getTasks(token).map { it.toDomain() }
        }
    }

    override suspend fun createTask(title: String, description: String): Result<Task> {
        return runCatching {
            val token = getToken() ?: throw IllegalStateException("Not authenticated")
            apiService.createTask(token, title, description).toDomain()
        }
    }

    override suspend fun getTaskById(id: String): Result<Task?> {
        return runCatching {
            val tasks = getTasks().getOrThrow()
            tasks.find { it.id == id }
        }
    }
}

private fun com.myfamily.app.data.remote.dto.TaskDto.toDomain(): Task = Task(
    id = id,
    title = title,
    description = description,
    completed = completed,
    createdAt = createdAt
)
