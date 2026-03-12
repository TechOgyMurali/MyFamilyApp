package com.myfamily.app.di

import com.myfamily.app.data.remote.ApiService
import com.myfamily.app.data.remote.createHttpClient
import com.myfamily.app.data.repository.AuthRepositoryImpl
import com.myfamily.app.data.repository.TaskRepositoryImpl
import com.myfamily.app.domain.repository.AuthRepository
import com.myfamily.app.domain.repository.TaskRepository
import com.myfamily.app.domain.usecase.CreateTaskUseCase
import com.myfamily.app.domain.usecase.GetTasksUseCase
import com.myfamily.app.domain.usecase.LoginUseCase
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
    single { createHttpClient() }
    single { ApiService(get()) }

    single<AuthRepository> { AuthRepositoryImpl(get()) }
    single<TaskRepository> {
        TaskRepositoryImpl(get()) { get<AuthRepository>().getCurrentUser()?.token }
    }

    singleOf(::LoginUseCase)
    singleOf(::GetTasksUseCase)
    singleOf(::CreateTaskUseCase)
}
