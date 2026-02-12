package com.example.wasmerror

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow

class GreetingViewModelWithRepo(private val repository: GreetingRepository) : ViewModel() {

    fun getGreeting(): Flow<String> = repository.getGreeting()

}