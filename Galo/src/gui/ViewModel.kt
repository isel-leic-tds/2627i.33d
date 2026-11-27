package gui

import androidx.compose.runtime.*
import model.*
import storage.TextFileStorage
import storage.mongo.MongoDriver
import storage.mongo.MongoStorage

const val baseNameStorage = "games"

class TextFileViewModel:
    ViewModel(TextFileStorage(baseNameStorage, GameSerializer))

class MongoViewModel(
    val driver: MongoDriver = MongoDriver("galo"),
    gs: GameStorage = MongoStorage(baseNameStorage, driver, GameSerializer)
): ViewModel(gs) {
    override fun exit() { super.exit(); driver.close() }
}

enum class EditNameFor(val text: String) { START("start"), JOIN("join") }

open class ViewModel(gs: GameStorage) {
    var clash by mutableStateOf(Clash(gs))
    private set

    val game get() = (clash as ClashRun).game
    val isRun get() = clash is ClashRun
    val canNew get() = clash.canNew
    val sidePlayer get() = (clash as ClashRun).side

    var editName by mutableStateOf<EditNameFor?>(null)
    private set

    fun start() { editName = EditNameFor.START }
    fun join() { editName = EditNameFor.JOIN }
    fun cancelEdit() { editName = null }
    fun action(name: Name) = exec {
        when (editName as EditNameFor) {
            EditNameFor.START -> start(name)
            EditNameFor.JOIN -> join(name)
        }.also { editName = null }
    }

    private fun exec(fx: Clash.() -> Clash) {
        try { clash = clash.fx() }
        catch (ex: IllegalStateException) { errorMessage= ex.message }
    }

    var errorMessage by mutableStateOf<String?>(null)
    private set
    fun hideMessage() { errorMessage = null }

    fun new() = exec {
        if (!showScore) newBoard() else clash
    }
    fun play(pos: Position) = exec { play(pos) }
    fun refresh() = exec { refresh() }

    var showScore by mutableStateOf(false)
    private set

    fun showScore() { showScore = true }
    fun hideScore() { showScore = false }

    open fun exit() { clash.deleteIfOwner() }
}