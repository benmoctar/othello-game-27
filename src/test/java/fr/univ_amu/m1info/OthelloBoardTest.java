package fr.univ_amu.m1info;

import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoard;
import fr.univ_amu.m1info.board_game_library.othello.model.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OthelloBoardTest {

    private OthelloBoard board;

    @BeforeEach
    void setUp() {
        board = new OthelloBoard(8);
    }

    @Test
    void testIsEmpty() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                assertTrue(board.getPiece(i, j) ==null);
            }
        }

    }

    @Test
    void testSetAndGetPiece() {
        board.setPiece(3, 3, PlayerColor.BLACK);
        assertEquals(PlayerColor.BLACK, board.getPiece(3, 3));
        assertFalse(board.getPiece(3, 3)==null);
    }

    @Test
    void testIsInBoard() {
        assertTrue(board.isInBoard(0, 0));
        assertTrue(board.isInBoard(7, 7));
        assertFalse(board.isInBoard(-1, 0));
        assertFalse(board.isInBoard(0, 8));
    }

    @Test
    void testGetPieceInvalid() {
        assertNull(board.getPiece(-1, -1));
    }

    @Test
    void testSetPieceInvalid() {
        board.setPiece(-1, 5, PlayerColor.BLACK);
    }

    @Test
    void testCountPieces() {
        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(0, 1, PlayerColor.BLACK);
        board.setPiece(1, 1, PlayerColor.WHITE);
        board.setPiece(1, 2, PlayerColor.WHITE);

        assertEquals(2, board.countPieces(PlayerColor.BLACK));
        assertEquals(2, board.countPieces(PlayerColor.WHITE));
    }
    @Test
    void testGetSize() {
        assertEquals(8, board.getSize());
    }
}