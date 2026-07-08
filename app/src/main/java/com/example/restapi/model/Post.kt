package com.example.restapi.model

data class Post(
    val userId: Int,
    val id: Int,
    val title: String, // Caption
    val body: String,
    val userName: String = "User Name", // Placeholder
    val userImageUrl: String = "https://via.placeholder.com/150", // Placeholder
    val postImageUrl: String? = "https://via.placeholder.com/600/92c952", // Placeholder
    val timestamp: String = "2 hours ago" // Placeholder
)
