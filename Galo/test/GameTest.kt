import kotlin.test.*
import model.*

class GameTest {
    @Test fun initialGameState() {
        val (first, state, board, score) = Game()
        assertEquals(Player.X, first)
        assertTrue(board.isEmpty())
        val s = assertIs<Run>(state)
        assertEquals(Player.X, s.turn)
        assertEquals("{X=0, O=0, null=0}", score.toString())
    }
    @Test fun playMoveUpdatesBoardAndTurn() {
        val pos = Position.all.random()
        (val state, val board) = Game().play(pos)
        assertEquals(Player.X, board[pos])
        assertEquals(Player.O, assertIs<Run>(state).turn)
    }
    @Test fun playMoveOnUsedPositionThrows() {
        val pos = Position.all.random()
        val game = Game().play(pos)
        assertFailsWith<IllegalStateException> { game.play(pos) }
    }

    // Helper function to play a list of moves
    private fun playMoves(vararg moves:Int): Game =
        moves.fold(Game()) { g, pos -> g.play(Position(pos)) }

    @Test fun winDetection() {
        // O X - | O X - | - X -
        (val state, val score) = playMoves(1,0,4,3,7)  // X wins
        assertEquals(Player.X, assertIs<Win>(state).winner)
        assertEquals(1, score[Player.X])
    }
    @Test fun drawDetection() {
        // X O X | X O O | O X X
        (val state, val score) = playMoves(0,1,2,4,3,5,7,6,8)
        assertIs<Draw>(state)
        assertEquals(1, score[null])
    }
    @Test fun newGameSwitchesFirstPlayer() {
        val game = playMoves(0,1,2)
        assertIs<Run>(game.state)
        assertFalse(game.board.isEmpty())
        with(game.new()) {
            assertEquals(game.first.other, first)
            assertTrue(board.isEmpty())
            assertIs<Run>(state)
            assertEquals(0, game.score.values.sum())
            assertEquals(1, score[game.first])
        }
    }
    @Test fun tryToPlayAfterWinThrows() {
        val game = playMoves(1,0,4,3,7) // X wins
        assertIs<Win>(game.state)
        assertFailsWith<IllegalStateException> {
            val emptyPos = (Position.all - game.board.keys).random()
            game.play(emptyPos) // Cannot play after win
        }
    }
}
