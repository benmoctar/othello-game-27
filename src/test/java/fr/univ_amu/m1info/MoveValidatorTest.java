package fr.univ_amu.m1info;

import fr.univ_amu.m1info.board_game_library.othello.model.MoveValidator;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoard;
import fr.univ_amu.m1info.board_game_library.othello.model.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MoveValidatorTest {

    private OthelloBoard board;
    private MoveValidator validator;

    @BeforeEach
    public void setUp() {
        board = new OthelloBoard(8);
        validator = new MoveValidator(board);
    }

    @Test
    public void testIsValidMoveOnOccupiedCell() {
        board.setPiece(3, 3, PlayerColor.BLACK);
        assertFalse(validator.isValidMove(3, 3, PlayerColor.WHITE));
    }

    @Test
    public void testIsValidMoveWithNoOpponentPieces() {
        // Empty board should have no valid moves
        assertFalse(validator.isValidMove(0, 0, PlayerColor.BLACK));
    }

    @Test
    public void testHasValidMovesOnEmptyBoard() {
        assertFalse(validator.hasValidMoves(PlayerColor.BLACK));
    }

    @Test
    public void testSetupInitialPositionAndCheckValidMoves() {
        // Set up initial Othello position
        board.setPiece(3, 3, PlayerColor.WHITE);
        board.setPiece(3, 4, PlayerColor.BLACK);
        board.setPiece(4, 3, PlayerColor.BLACK);
        board.setPiece(4, 4, PlayerColor.WHITE);

        // These should be valid moves for black
        assertTrue(validator.isValidMove(2, 3, PlayerColor.BLACK));
        assertTrue(validator.isValidMove(3, 2, PlayerColor.BLACK));
        assertTrue(validator.isValidMove(4, 5, PlayerColor.BLACK));
        assertTrue(validator.isValidMove(5, 4, PlayerColor.BLACK));
    }
}