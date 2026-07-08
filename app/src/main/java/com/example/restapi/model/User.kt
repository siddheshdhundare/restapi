package com.example.restapi.model

import com.google.gson.annotations.SerializedName

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val website: String
)
