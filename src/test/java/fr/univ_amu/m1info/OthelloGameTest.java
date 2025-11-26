package fr.univ_amu.m1info;

import fr.univ_amu.m1info.board_game_library.othello.model.GameResult;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloGame;
import fr.univ_amu.m1info.board_game_library.othello.model.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OthelloGameTest {

    private OthelloGame game;

    @BeforeEach
    public void setUp() {
        game = new OthelloGame();
    }

    @Test
    public void testInitialBoardSetup() {
        assertEquals(PlayerColor.BLACK, game.getCurrentPlayer());
        assertEquals(8, game.getBoardSize());

        // Check initial pieces
        assertEquals(PlayerColor.WHITE, game.getPieceAt(3, 3));
        assertEquals(PlayerColor.WHITE, game.getPieceAt(4, 4));
        assertEquals(PlayerColor.BLACK, game.getPieceAt(3, 4));
        assertEquals(PlayerColor.BLACK, game.getPieceAt(4, 3));
    }

    @Test
    public void testMakeValidMove() {
        assertTrue(game.makeMove(2, 3)); // Valid initial move for black
        assertEquals(PlayerColor.WHITE, game.getCurrentPlayer());
    }

    @Test
    public void testMakeInvalidMove() {
        assertFalse(game.makeMove(0, 0)); // Invalid move
        assertEquals(PlayerColor.BLACK, game.getCurrentPlayer()); // Player shouldn't change
    }

    @Test
    public void testGameResultAfterInitialization() {
        GameResult result = game.getGameResult();
        assertEquals(2, result.blackScore());
        assertEquals(2, result.whiteScore());
        assertNull(result.winner()); // Tie at start
    }

    @Test
    public void testHasValidMoves() {
        assertTrue(game.hasValidMoves()); // Should have valid moves at start
    }
}