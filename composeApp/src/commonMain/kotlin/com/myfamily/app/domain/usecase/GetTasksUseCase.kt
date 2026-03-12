package com.myfamily.app.domain.usecase

import com.myfamily.app.domain.model.Task
import com.myfamily.app.domain.repository.TaskRepository

class GetTasksUseCase(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(): Result<List<Task>> = taskRepository.getTasks()
}
