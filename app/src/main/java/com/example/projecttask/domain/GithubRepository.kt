package com.example.projecttask.domain

import com.example.projecttask.core.network.model.GitHubUser
import com.example.projecttask.core.network.model.GitHubUsersResponse

interface GithubRepository {
    suspend fun getUserName(userName: String): List<GitHubUser>
}