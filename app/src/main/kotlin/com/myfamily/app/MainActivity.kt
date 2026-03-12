package com.myfamily.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import com.myfamily.app.domain.repository.AuthRepository
import com.myfamily.app.presentation.navigation.NavController
import com.myfamily.app.presentation.navigation.Screen
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {

    private val authRepository: AuthRepository by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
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
}
