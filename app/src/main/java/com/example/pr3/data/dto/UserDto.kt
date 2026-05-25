package com.example.pr3.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserDto(

    val id: Int,

    val firstName: String,

    val lastName: String,

    val username: String,

    val email: String,

    val image: String
)
