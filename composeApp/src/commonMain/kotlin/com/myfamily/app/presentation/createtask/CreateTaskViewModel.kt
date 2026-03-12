package com.myfamily.app.presentation.createtask

import com.myfamily.app.domain.usecase.CreateTaskUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CreateTaskUiState(
    val title: String = "",
    val description: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val taskCreated: Boolean = false
)

class CreateTaskViewModel(
    private val createTaskUseCase: CreateTaskUseCase,
    private val onTaskCreated: () -> Unit
) {
    private val scope = CoroutineScope(Dispatchers.Default + Job())
    private val _uiState = MutableStateFlow(CreateTaskUiState())
    val uiState: StateFlow<CreateTaskUiState> = _uiState.asStateFlow()

    fun updateTitle(title: String) {
        _uiState.value = _uiState.value.copy(title = title, error = null)
    }

    fun updateDescription(description: String) {
        _uiState.value = _uiState.value.copy(description = description, error = null)
    }

    fun createTask() {
        scope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            createTaskUseCase(_uiState.value.title, _uiState.value.description)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        taskCreated = true,
                        title = "",
                        description = ""
                    )
                    onTaskCreated()
                }
                .onFailure { e ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = e.message ?: "Failed to create task"
                    )
                }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}
