package com.example.wasmerror

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class GreetingViewModelDirectly : ViewModel() {

    private val platform = getPlatform()

    fun getGreeting(): Flow<String> = flowOf("Hello, ${platform.name}!")

}