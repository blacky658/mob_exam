package com.example.examprob.data.remote

import retrofit2.http.Body
import retrofit2.http.POST

data class LoginRequest(
    val identity: String,
    val password: String
)

data class LoginResponse(
    val token: String
)

interface AuthApi {
    @POST("/api/collections/users/auth-with-password")
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse
}