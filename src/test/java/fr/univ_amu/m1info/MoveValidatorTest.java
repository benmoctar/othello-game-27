package fr.univ_amu.m1info;

import fr.univ_amu.m1info.board_game_library.othello.model.Direction;
import fr.univ_amu.m1info.board_game_library.othello.model.MoveValidator;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoard;
import fr.univ_amu.m1info.board_game_library.othello.model.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MoveValidatorTest {

    private OthelloBoard board;
    private MoveValidator validator;

    @BeforeEach
    void setUp() {
        board = new OthelloBoard(8);
        validator = new MoveValidator(board);
    }

    @Test
    void testIsValidMoveBasic() {
        board.setPiece(3, 3, PlayerColor.BLACK);
        board.setPiece(3, 4, PlayerColor.WHITE);
        assertTrue(validator.isValidMove(3, 5, PlayerColor.BLACK));
    }

    @Test
    void testInvalidMoveNotEmpty() {
        board.setPiece(2, 2, PlayerColor.BLACK);
        board.setPiece(1, 3, PlayerColor.BLACK);
        assertFalse(validator.isValidMove(1, 3, PlayerColor.WHITE));
    }

    @Test
    void testInvalidMoveNoCapture() {
        board.setPiece(2, 2, PlayerColor.BLACK);
        board.setPiece(1, 3, PlayerColor.WHITE);
        // Jouer en bas de case BLACK sans capturer l'ennemi
        assertFalse(validator.isValidMove(3, 2, PlayerColor.BLACK));
    }

    @Test
    void testHasValidMoves() {
        // pour un plateau vide il y'a aucun coup valide
        assertFalse(validator.hasValidMoves(PlayerColor.BLACK));

        board.setPiece(3, 3, PlayerColor.BLACK);
        board.setPiece(3, 4, PlayerColor.WHITE);
        assertTrue(validator.hasValidMoves(PlayerColor.BLACK));
        //ici le coup valide est (3,5,BLACK) et on capture la case (3,4,WHITE)
    }

    @Test
    public void testHasFlippablePiecesInDirection_ValidCapture() {
        final PlayerColor player = PlayerColor.BLACK;
        final PlayerColor opponent = player.opposite();
        board.setPiece(3, 4, player);
        board.setPiece(3, 3, opponent);
        final int moveRow = 3;
        final int moveCol = 2;
        final int dRow = 0;
        final int dCol = 1;    // Direction vers la droite a partir de la case (3,2) de moveRow et moveCol
        assertTrue(validator.hasFlippablePiecesInDirection(moveRow, moveCol, Direction.EAST, player));
    }

}