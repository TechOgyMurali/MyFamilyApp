package com.myfamily.app.presentation.navigation

sealed class Screen(val route: String) {
    data object Login : Screen("login")
    data object TaskList : Screen("task_list")
    data object CreateTask : Screen("create_task")
}
