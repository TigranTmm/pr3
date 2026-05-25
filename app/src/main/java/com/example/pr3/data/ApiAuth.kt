package com.example.pr3.data

import com.example.pr3.data.dto.LoginRequestDto
import com.example.pr3.data.dto.LoginResponseDto
import com.example.pr3.data.dto.UserDto
import com.example.pr3.data.dto.UsersResponseDto
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class AuthApi(
    private val client: HttpClient
) {

    suspend fun login(
        username: String,
        password: String
    ): LoginResponseDto {

        return client.post(
            "https://dummyjson.com/auth/login"
        ) {

            contentType(ContentType.Application.Json)

            setBody(
                LoginRequestDto(
                    username,
                    password
                )
            )
        }.body()
    }

    suspend fun getUsers(
        token: String
    ): UsersResponseDto {

        return client.get(
            "https://dummyjson.com/users"
        ) {

            header(
                "Authorization",
                "Bearer $token"
            )
        }.body()
    }

    suspend fun getUserById(
        id: Int,
        token: String
    ): UserDto {

        return client.get(
            "https://dummyjson.com/users/$id"
        ) {

            header(
                "Authorization",
                "Bearer $token"
            )
        }.body()
    }
}