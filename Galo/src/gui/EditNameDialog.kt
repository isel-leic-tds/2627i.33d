package gui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import model.*

/** Apresenta a pontuação acumulada e bloqueia a janela do jogo até ser fechada. */
@Composable
fun EditNameDialog(editNameFor: EditNameFor, onCancel: () -> Unit, onAction: (Name)->Unit) {
    var name by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onCancel,
        title = { Text("Name for ${editNameFor.text}") },
        text = {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name of game") },
            )
        },
        dismissButton = {
            TextButton(onClick = onCancel) { Text("cancel") }
        },
        confirmButton = {
            TextButton(
                onClick = { onAction(Name(name)) },
                enabled = Name.isValid(name)
            ) { Text(editNameFor.text) }
        }
    )
}
