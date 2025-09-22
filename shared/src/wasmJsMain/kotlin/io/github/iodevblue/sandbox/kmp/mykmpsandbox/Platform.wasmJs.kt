package io.github.iodevblue.sandbox.kmp.mykmpsandbox

class WasmPlatform: Platform {
    override val name: String = "Web with Kotlin/Wasm"
}

actual fun getPlatform(): Platform = WasmPlatform()