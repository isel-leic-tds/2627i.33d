package gui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.*
import model.*

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        state = WindowState(size = DpSize(325.dp, 420.dp))
    ) {
        App(onExit = ::exitApplication)
    }
}

@Composable
fun FrameWindowScope.App(onExit: () -> Unit) {
    val vm = remember { TextFileViewModel() /* MongoViewModel()*/ }
    MenuBar {
        Menu("Game") {
            Item("Start game", onClick = vm::start)
            Item("Join game", onClick = vm::join)
            Item("Refresh", onClick = vm::refresh, enabled = vm.isRun)
            Item("New board", onClick = vm::new, enabled = vm.canNew)
            Item("Score", onClick = vm::showScore, enabled = vm.isRun)
            Item("Exit", onClick = { vm.exit(); onExit() })
        }
    }
    MaterialTheme {
        if (vm.isRun) {
            Column {
                Board(vm.game.board, onClick = vm::play)
                StatusBar(vm.game.state, vm.sidePlayer)
            }
        }
        if (vm.showScore)
            ScoreInfo(score = vm.game.score, onClose = vm::hideScore)
        vm.editName?.let{
            EditNameDialog(it, onCancel = vm::cancelEdit, onAction = vm::action)
        }
        vm.errorMessage?.let{ ErrorMessage(it, onOk = vm::hideMessage)}
    }
}
