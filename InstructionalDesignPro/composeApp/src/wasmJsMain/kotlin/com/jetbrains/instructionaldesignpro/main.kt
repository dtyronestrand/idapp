package com.jetbrains.instructionaldesignpro

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.CanvasBasedWindow

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    CanvasBasedWindow("InstructionalDesignPro") {
        App()
    }
}
