package com.example.restapi.api

import com.example.restapi.model.Post
import com.example.restapi.model.User
import retrofit2.http.GET

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>

    @GET("posts")
    suspend fun getPosts(): List<Post>
}
