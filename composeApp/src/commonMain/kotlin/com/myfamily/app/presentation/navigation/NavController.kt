package com.myfamily.app.presentation.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class NavController(initialRoute: Screen) {
    var currentScreen by mutableStateOf(initialRoute)
        private set

    fun navigateTo(screen: Screen) {
        currentScreen = screen
    }

    fun navigateBack(): Boolean {
        return when (currentScreen) {
            is Screen.Login -> false
            is Screen.TaskList -> false
            is Screen.CreateTask -> {
                currentScreen = Screen.TaskList
                true
            }
        }
    }
}
