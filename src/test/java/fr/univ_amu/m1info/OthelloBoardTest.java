package fr.univ_amu.m1info;

import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoard;
import fr.univ_amu.m1info.board_game_library.othello.model.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OthelloBoardTest {

    private OthelloBoard board;

    @BeforeEach
    public void setUp() {
        board = new OthelloBoard(8);
    }

    @Test
    public void testInitialBoardIsEmpty() {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                assertTrue(board.isEmpty(i, j));
            }
        }
    }

    @Test
    public void testSetAndGetPiece() {
        board.setPiece(0, 0, PlayerColor.BLACK);
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0));
        assertFalse(board.isEmpty(0, 0));
    }

    @Test
    public void testIsValidPosition() {
        assertTrue(board.isValidPosition(0, 0));
        assertTrue(board.isValidPosition(7, 7));
        assertFalse(board.isValidPosition(-1, 0));
        assertFalse(board.isValidPosition(0, -1));
        assertFalse(board.isValidPosition(8, 0));
        assertFalse(board.isValidPosition(0, 8));
    }

    @Test
    public void testCountPieces() {
        assertEquals(0, board.countPieces(PlayerColor.BLACK));
        assertEquals(0, board.countPieces(PlayerColor.WHITE));

        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(0, 1, PlayerColor.BLACK);
        board.setPiece(1, 0, PlayerColor.WHITE);

        assertEquals(2, board.countPieces(PlayerColor.BLACK));
        assertEquals(1, board.countPieces(PlayerColor.WHITE));
    }
}