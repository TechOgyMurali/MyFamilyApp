package com.myfamily.app

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.myfamily.app.presentation.createtask.CreateTaskScreen
import com.myfamily.app.presentation.createtask.CreateTaskViewModel
import com.myfamily.app.presentation.login.LoginScreen
import com.myfamily.app.presentation.login.LoginViewModel
import com.myfamily.app.presentation.navigation.NavController
import com.myfamily.app.presentation.navigation.Screen
import com.myfamily.app.presentation.tasklist.TaskListScreen
import com.myfamily.app.presentation.tasklist.TaskListViewModel
import com.myfamily.app.ui.theme.MyFamilyAppTheme
import org.koin.compose.koinInject

@Composable
fun App(
    navController: NavController,
    authRepository: com.myfamily.app.domain.repository.AuthRepository,
    loginUseCase: com.myfamily.app.domain.usecase.LoginUseCase = koinInject(),
    getTasksUseCase: com.myfamily.app.domain.usecase.GetTasksUseCase = koinInject(),
    createTaskUseCase: com.myfamily.app.domain.usecase.CreateTaskUseCase = koinInject()
) {
    val startScreen = if (authRepository.isLoggedIn()) Screen.TaskList else Screen.Login
    // NavController is expected to be created with startScreen by the platform entry point

    MyFamilyAppTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            when (val screen = navController.currentScreen) {
                is Screen.Login -> {
                    val viewModel = remember {
                        LoginViewModel(loginUseCase) { navController.navigateTo(Screen.TaskList) }
                    }
                    LoginScreen(viewModel = viewModel)
                }
                is Screen.TaskList -> {
                    val viewModel = remember { TaskListViewModel(getTasksUseCase) }
                    TaskListScreen(
                        viewModel = viewModel,
                        onCreateTaskClick = { navController.navigateTo(Screen.CreateTask) },
                        onLogout = {
                            authRepository.logout()
                            navController.navigateTo(Screen.Login)
                        }
                    )
                }
                is Screen.CreateTask -> {
                    val viewModel = remember {
                        CreateTaskViewModel(createTaskUseCase) { navController.navigateBack() }
                    }
                    CreateTaskScreen(
                        viewModel = viewModel,
                        onBack = { navController.navigateBack() }
                    )
                }
            }
        }
    }
}
