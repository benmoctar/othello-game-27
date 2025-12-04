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
    public void testInitializeBoard() {
        assertEquals(PlayerColor.BLACK, game.getCurrentPlayer()); //depuis le constructeur
        assertEquals(8, game.getBoardSize());
        assertEquals(PlayerColor.WHITE, game.getPieceAt(3, 3));
        assertEquals(PlayerColor.WHITE, game.getPieceAt(4, 4));
        assertEquals(PlayerColor.BLACK, game.getPieceAt(3, 4));
        assertEquals(PlayerColor.BLACK, game.getPieceAt(4, 3));
    }

    @Test
    public void testMakeMoveValid() {
        assertTrue(game.makeMove(2, 3)); // Valid move for black
        assertEquals(PlayerColor.WHITE, game.getCurrentPlayer());
    }

    @Test
    public void testMakeMoveInvalid() {
        assertFalse(game.makeMove(0, 0));
        //le joueur ne change pas puisque il n'a pas fait un mouvement
        assertEquals(PlayerColor.BLACK, game.getCurrentPlayer());
    }

    @Test
    public void testGameResultAfterInitialization() {
        GameResult result = game.getGameResult();
        assertEquals(2, result.blackScore());
        assertEquals(2, result.whiteScore());
    }

    @Test
    public void testHasValidMoves() {
        // valid move au debut pour le joueur BLACK
        assertTrue(game.hasValidMoves());
    }
    @Test
    public void testBoardSize() {
        assertEquals(8, game.getBoardSize());
    }
   @Test
    public void testPieceAt() {
        assertEquals(PlayerColor.WHITE, game.getPieceAt(3, 3));
   }
   @Test
    public void testGetCurrentPlayer() {
       assertEquals(PlayerColor.BLACK, game.getCurrentPlayer());
    }
    @Test
    public void testIsValidMoveFacade() {
        assertTrue(game.isValidMove(2, 3));
        assertFalse(game.isValidMove(0, 0));
    }
}