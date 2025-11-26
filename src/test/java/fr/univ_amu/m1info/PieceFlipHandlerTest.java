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
    public void testFlipPiecesInOneDirection() {
        // Configuration correcte pour Othello: B W W B (sandwich valide)
        // Noir joue en (0,3) et doit retourner les blancs entre (0,1) et (0,2)
        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(0, 1, PlayerColor.WHITE);
        board.setPiece(0, 2, PlayerColor.WHITE);

        // Place black at position (0, 3) - c'est le coup qui crée le sandwich
        flipHandler.flipPieces(0, 3, PlayerColor.BLACK);

        // Les pièces blanches entre les deux noirs doivent être retournées
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0)); // Déjà noir
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 1)); // Devient noir
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 2)); // Devient noir
        // (0,3) n'est pas encore placé par flipHandler, c'est le coup initial
    }
/*
    @Test
    public void testNoFlipWhenNoSandwich() {
        // Configuration: B W B - pas de sandwich car pas de pièce amie après
        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(0, 1, PlayerColor.WHITE);

        // Place black at position (0, 2)
        flipHandler.flipPieces(0, 2, PlayerColor.BLACK);

        // Aucune pièce ne doit être retournée (pas de sandwich)
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0));
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 1));
        // (0,2) n'est pas placé par flipHandler
    }
*/
    /*@Test
    public void testFlipInMultipleDirections() {
        // Test un flip en plusieurs directions
        // Configuration en croix: blanc entouré de noirs
        board.setPiece(2, 2, PlayerColor.WHITE);

        // Noirs autour pour créer des sandwiches
        board.setPiece(2, 1, PlayerColor.BLACK); // gauche
        board.setPiece(2, 3, PlayerColor.BLACK); // droite
        board.setPiece(1, 2, PlayerColor.BLACK); // haut
        board.setPiece(3, 2, PlayerColor.BLACK); // bas

        // Noir joue à la position (2,4) pour flip horizontal
        board.setPiece(2, 0, PlayerColor.BLACK); // autre noir pour sandwich
        flipHandler.flipPieces(2, 4, PlayerColor.BLACK);

        // La pièce blanche en (2,2) devrait être retournée
        assertEquals(PlayerColor.BLACK, board.getPiece(2, 2));
    }*/

    @Test
    public void testNoFlipWhenEmptyBetween() {
        // Configuration: B _ W B - case vide entre, pas de flip
        board.setPiece(0, 0, PlayerColor.BLACK);
        // (0,1) est vide
        board.setPiece(0, 2, PlayerColor.WHITE);

        flipHandler.flipPieces(0, 3, PlayerColor.BLACK);

        // Aucun flip ne doit se produire
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0));
        assertNull(board.getPiece(0, 1)); // reste vide
        assertEquals(PlayerColor.WHITE, board.getPiece(0, 2)); // reste blanc
    }

    @Test
    public void testFlipDiagonal() {
        // Test flip en diagonale
        // Configuration diagonale: B - W - _
        board.setPiece(1, 1, PlayerColor.BLACK);
        board.setPiece(2, 2, PlayerColor.WHITE);

        // Noir joue en (3,3) pour créer un sandwich diagonal
        flipHandler.flipPieces(3, 3, PlayerColor.BLACK);

        // La pièce blanche en (2,2) devrait être retournée
        assertEquals(PlayerColor.BLACK, board.getPiece(2, 2));
    }

    @Test
    public void testComplexFlipScenario() {
        // Scénario plus complexe avec plusieurs pièces à retourner
        // Configuration: B W W W _
        board.setPiece(0, 0, PlayerColor.BLACK);
        board.setPiece(0, 1, PlayerColor.WHITE);
        board.setPiece(0, 2, PlayerColor.WHITE);
        board.setPiece(0, 3, PlayerColor.WHITE);

        // Noir joue en (0,4) - doit retourner toutes les blanches entre
        flipHandler.flipPieces(0, 4, PlayerColor.BLACK);

        // Toutes les pièces doivent devenir noires
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 0));
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 1));
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 2));
        assertEquals(PlayerColor.BLACK, board.getPiece(0, 3));
    }
}