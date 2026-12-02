package gui

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.window.*
import kotlin.concurrent.thread

fun main() {
    application(exitProcessOnExit = false) {
        Window(onCloseRequest = ::exitApplication, title = "Coroutine test") {
            var clickable by remember { mutableStateOf(true) }
            Row{
                Button(enabled = clickable, onClick = {
                    clickable = false
                    println("Click")
                    thread {  // Pode não funcionar
                        log("clicked")
                        repeat(5) { Thread.sleep(1000); print(".") }
                        clickable = true
                    }
                }) { Text("Click me") }
                Checkbox(checked = clickable, enabled = !clickable,
                    onCheckedChange = { clickable = true }
                )
            }
        }
    }
}