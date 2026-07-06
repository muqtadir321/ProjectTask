package com.example.projecttask.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecttask.core.network.model.GitHubUser
import com.example.projecttask.domain.GithubRepository
import kotlinx.coroutines.launch

class GithubViewModel(private val repository: GithubRepository): ViewModel() {

    var users by mutableStateOf<List<GitHubUser>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    fun loadData(userName: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                users = repository.getUserName(userName)
            } catch (e: Exception) {
                errorMessage = e.message ?: "Something went wrong, please try again"
                users = emptyList()
            } finally {
                isLoading = false
            }
        }
    }
}