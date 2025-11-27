package fr.univ_amu.m1info;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoard;
import fr.univ_amu.m1info.board_game_library.othello.model.PieceFlipHandler;
import fr.univ_amu.m1info.board_game_library.othello.model.PlayerColor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PieceFlipHandlerTest {

    private OthelloBoard board;
    private PieceFlipHandler flipHandler;

    @BeforeEach
    public void setUp() {
        board = new OthelloBoard(8);
        flipHandler = new PieceFlipHandler(board);
    }

    @Test
    public void testFlipPiecesHorizontal() {

        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(0, 1, PlayerColor.WHITE);
        board.setPiece(0, 2, PlayerColor.WHITE);


        flipHandler.flipPieces(0, 3, PlayerColor.BLACK);

        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0));
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 1));
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 2));
    }

    @Test
    public void testFlipPiecesVertical() {
        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(1, 0, PlayerColor.WHITE);
        board.setPiece(2, 0, PlayerColor.WHITE);

        flipHandler.flipPieces(3, 0, PlayerColor.BLACK);

        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0));
        assertEquals(PlayerColor.BLACK, board.getPiece(1, 0));
        assertEquals(PlayerColor.BLACK, board.getPiece(2, 0));
    }

    @Test
    public void testFlipPiecesDiagonal() {
        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(1, 1, PlayerColor.WHITE);
        board.setPiece(2, 2, PlayerColor.WHITE);

        flipHandler.flipPieces(3, 3, PlayerColor.BLACK);

        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0));
        assertEquals(PlayerColor.BLACK, board.getPiece(1, 1));
        assertEquals(PlayerColor.BLACK, board.getPiece(2, 2));
    }

    @Test
    public void testNoFlipWhenNoSandwich() {
        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(0, 1, PlayerColor.WHITE);
        flipHandler.flipPieces(0, 3, PlayerColor.BLACK);
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0));
        assertEquals(PlayerColor.WHITE, board.getPiece(0, 1)); // ça reste WHITE
    }

    @Test
    public void testNoFlipWhenEmptyBetween() {
        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(0, 2, PlayerColor.WHITE);
        flipHandler.flipPieces(0, 3, PlayerColor.BLACK);
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0));
        assertNull(board.getPiece(0, 1)); // on a une case vide
        assertEquals(PlayerColor.WHITE, board.getPiece(0, 2)); // ça reste WHITE
    }


    @Test
    public void testFlipScenarioComplex() {
        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(0, 1, PlayerColor.WHITE);
        board.setPiece(0, 2, PlayerColor.WHITE);
        board.setPiece(0, 3, PlayerColor.WHITE);
        flipHandler.flipPieces(0, 4, PlayerColor.BLACK);
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0));
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 1));
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 2));
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 3));
    }
}