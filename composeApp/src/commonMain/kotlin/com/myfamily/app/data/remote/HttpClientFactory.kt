package com.myfamily.app.data.remote

import io.ktor.client.HttpClient

expect fun createHttpClient(): HttpClient
