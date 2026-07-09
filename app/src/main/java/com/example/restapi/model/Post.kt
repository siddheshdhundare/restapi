package com.example.restapi.model

import java.io.Serializable

data class Post(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String = "",
    val userName: String = "User Name",
    val userImageUrl: String = "https://via.placeholder.com/150",
    val postImageUrl: String? = "https://via.placeholder.com/600/92c952",
    val timestamp: String = "2 hours ago"
) : Serializable
