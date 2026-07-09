package com.example.restapi.model

import java.io.Serializable

data class Comment(
    val commentId: Int,
    val postId: Int,
    val userId: Int,
    val userName: String,
    val userProfileImage: String,
    val commentText: String,
    val createdAt: String
) : Serializable
