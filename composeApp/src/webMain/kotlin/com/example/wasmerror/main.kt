package com.example.wasmerror

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport
import com.example.wasmerror.di.initDi

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    initDi {
        printLogger()
    }

    ComposeViewport {
        App()
    }
}