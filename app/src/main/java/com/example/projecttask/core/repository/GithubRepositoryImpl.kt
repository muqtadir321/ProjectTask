package com.example.projecttask.core.repository

import com.example.projecttask.core.network.ApiService
import com.example.projecttask.core.network.model.GitHubUser
import com.example.projecttask.core.network.model.GitHubUsersResponse
import com.example.projecttask.domain.GithubRepository

class GithubRepositoryImpl(private val apiService: ApiService): GithubRepository {
    override suspend fun getUserName(userName: String): List<GitHubUser> {
        val res=apiService.getUserNameFromGitHub(userName)
        if (res.isSuccessful){
            return res.body()?.items?:emptyList()
        }

        throw Exception("Error: ${res.code()} ${res.message()}")
    }
}