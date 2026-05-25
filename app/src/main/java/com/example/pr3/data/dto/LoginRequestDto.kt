package com.example.pr3.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDto(

    val username: String,

    val password: String
)