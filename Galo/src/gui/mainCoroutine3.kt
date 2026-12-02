package gui

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.window.*
import kotlinx.coroutines.*
import kotlin.time.Duration.Companion.seconds

fun main() {
    application(exitProcessOnExit = false) {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Coroutine test",
            state = WindowState(size = DpSize.Unspecified)
        ) {
            val scope = rememberCoroutineScope()
            var job: Job? by remember { mutableStateOf(null) }
            //var clickable by remember { mutableStateOf(true) }
            val clickable = job == null
            Row{
                Button(enabled = clickable, onClick = {
                    //clickable = false
                    println("Click")
                    job = scope.launch {
                        log("clicked")
                        repeat(5) {
                            delay(1.seconds)
                            print(".")
                        }
                        //clickable = true
                        job = null
                    }
                }) { Text("Click me") }
                Checkbox(checked = clickable, enabled = !clickable,
                    onCheckedChange = {
                        //clickable = true
                        job?.cancel()
                        job = null
                    }
                )
            }
        }
    }
}