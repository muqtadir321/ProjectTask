package com.example.projecttask.core.network

import com.example.projecttask.core.network.model.GitHubUsersResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("/search/users")
    suspend fun getUserNameFromGitHub(@Query("q") query:String): Response<GitHubUsersResponse>
}