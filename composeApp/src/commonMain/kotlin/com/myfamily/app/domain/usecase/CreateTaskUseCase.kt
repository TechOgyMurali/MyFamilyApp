package com.myfamily.app.domain.usecase

import com.myfamily.app.domain.model.Task
import com.myfamily.app.domain.repository.TaskRepository

class CreateTaskUseCase(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(title: String, description: String = ""): Result<Task> {
        if (title.isBlank()) return Result.failure(IllegalArgumentException("Title is required"))
        return taskRepository.createTask(title.trim(), description.trim())
    }
}
