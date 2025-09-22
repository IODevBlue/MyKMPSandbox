package io.github.iodevblue.sandbox.kmp.mykmpsandbox

import androidx.compose.ui.window.ComposeUIViewController
import kotlinx.cinterop.ExportObjCClass

fun MainViewController() = ComposeUIViewController { App() }

//@ExportObjCClass
//class MainViewController {
//    fun MainViewController() = ComposeUIViewController { App() }
//
//}