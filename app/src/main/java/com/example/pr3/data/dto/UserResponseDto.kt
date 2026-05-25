package com.example.pr3.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class UsersResponseDto(

    val users: List<UserDto>
)