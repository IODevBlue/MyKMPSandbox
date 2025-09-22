package io.github.iodevblue.sandbox.kmp.mykmpsandbox

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform