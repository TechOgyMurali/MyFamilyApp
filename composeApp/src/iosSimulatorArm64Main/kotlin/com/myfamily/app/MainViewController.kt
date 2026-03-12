package com.myfamily.app

import androidx.compose.runtime.remember
import androidx.compose.ui.window.ComposeUIViewController
import com.myfamily.app.di.appModule
import com.myfamily.app.domain.repository.AuthRepository
import com.myfamily.app.presentation.navigation.NavController
import com.myfamily.app.presentation.navigation.Screen
import org.koin.compose.koinInject
import org.koin.compose.KoinApplication

fun MainViewController() = ComposeUIViewController {
    KoinApplication(application = { modules(appModule) }) {
        val authRepository = koinInject<AuthRepository>()
        val navController = remember {
            NavController(
                if (authRepository.isLoggedIn()) Screen.TaskList else Screen.Login
            )
        }
        App(
            navController = navController,
            authRepository = authRepository
        )
    }
}
