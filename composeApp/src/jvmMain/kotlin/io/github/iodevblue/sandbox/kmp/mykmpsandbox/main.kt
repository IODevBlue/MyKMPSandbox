package io.github.iodevblue.sandbox.kmp.mykmpsandbox

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "MyKMPSandbox",
    ) {
        App()
    }
}