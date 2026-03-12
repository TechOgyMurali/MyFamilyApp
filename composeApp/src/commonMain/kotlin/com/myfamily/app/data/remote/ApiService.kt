package com.myfamily.app.data.remote

import com.myfamily.app.data.remote.dto.LoginRequestDto
import com.myfamily.app.data.remote.dto.LoginResponseDto
import com.myfamily.app.data.remote.dto.TaskDto
import com.myfamily.app.data.remote.dto.CreateTaskRequestDto
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class ApiService(private val httpClient: HttpClient) {

    suspend fun login(email: String, password: String): LoginResponseDto {
        return httpClient.post("$BASE_URL/auth/login") {
            contentType(ContentType.Application.Json)
            setBody(LoginRequestDto(email = email, password = password))
        }.body()
    }

    suspend fun getTasks(token: String): List<TaskDto> {
        return httpClient.get("$BASE_URL/tasks") {
            header("Authorization", "Bearer $token")
        }.body()
    }

    suspend fun createTask(token: String, title: String, description: String): TaskDto {
        return httpClient.post("$BASE_URL/tasks") {
            contentType(ContentType.Application.Json)
            header("Authorization", "Bearer $token")
            setBody(CreateTaskRequestDto(title = title, description = description))
        }.body()
    }

    companion object {
        // Replace with your API base URL
        const val BASE_URL = "https://api.example.com/v1"
    }
}
