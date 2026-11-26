package gui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import model.*

/** Apresenta a pontuação acumulada e bloqueia a janela do jogo até ser fechada. */
@Composable
fun ErrorMessage(message: String, onOk: () -> Unit) {
    AlertDialog(
        onDismissRequest = { },
        title = { Text("Error") },
        text = { Text(message) },
        confirmButton = { TextButton(onClick = onOk) { Text("ok") } }
    )
}
