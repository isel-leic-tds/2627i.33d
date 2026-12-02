package gui

import androidx.compose.material3.*
import androidx.compose.ui.window.*

fun log(msg: String) {
    println("[${Thread.currentThread().name}] $msg")
}

fun main() {
    log("start")
    application(exitProcessOnExit = false) {
        log("application start")
        Window(onCloseRequest = ::exitApplication, title = "Coroutine test") {
            log("window start")
            Button(onClick = {
                log("button click")
            }) { Text("Click me") }
        }
        log("application end")
    }
    log("finish")
}