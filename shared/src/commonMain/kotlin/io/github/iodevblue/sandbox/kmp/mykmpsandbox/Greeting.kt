package io.github.iodevblue.sandbox.kmp.mykmpsandbox

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }
}