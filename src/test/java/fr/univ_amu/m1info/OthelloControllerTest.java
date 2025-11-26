package fr.univ_amu.m1info;

//package fr.univ_amu.m1info.board_game_library.othello.controller;

import fr.univ_amu.m1info.board_game_library.graphics.BoardGameView;
import fr.univ_amu.m1info.board_game_library.othello.controller.OthelloController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.mockito.Mockito.*;

public class OthelloControllerTest {

    private OthelloController controller;
    private BoardGameView mockView;

    @BeforeEach
    public void setUp() {
        controller = new OthelloController();
        mockView = Mockito.mock(BoardGameView.class);
    }

    @Test
    public void testInitializeView() {
        controller.initializeViewOnStart(mockView);

        // Vérifier que drawBoard est appelé (64 cellules × 2 opérations)
        verify(mockView, times(64)).setCellColor(anyInt(), anyInt(), any());
        verify(mockView, times(64)).removeShapesAtCell(anyInt(), anyInt());

        // Vérifier que les 4 pièces initiales sont dessinées
        verify(mockView, times(4)).addShapeAtCell(anyInt(), anyInt(), any(), any());

        // Vérifier que les labels sont mis à jour
        verify(mockView, times(1)).updateLabeledElement(eq("currentPlayerLabel"), anyString());
        verify(mockView, times(1)).updateLabeledElement(eq("scoreLabel"), anyString());
    }

    @Test
    public void testNewGameButton() {
        controller.initializeViewOnStart(mockView);

        // Réinitialiser le compteur pour ignorer les appels d'initialisation
        Mockito.reset(mockView);

        // Simuler le clic sur le bouton nouvelle partie
        controller.buttonActionOnClick("newGameButton");

        // Vérifier que resetBoard est appelé une fois
        verify(mockView, times(1)).resetBoard();

        // Vérifier que le plateau est redessiné (64 cellules)
        verify(mockView, times(64)).setCellColor(anyInt(), anyInt(), any());
        verify(mockView, times(64)).removeShapesAtCell(anyInt(), anyInt());

        // Vérifier que les 4 pièces initiales sont dessinées
        verify(mockView, times(4)).addShapeAtCell(anyInt(), anyInt(), any(), any());

        // Vérifier que les labels sont mis à jour
        verify(mockView, times(1)).updateLabeledElement(eq("currentPlayerLabel"), anyString());
        verify(mockView, times(1)).updateLabeledElement(eq("scoreLabel"), anyString());
    }

    @Test
    public void testBoardActionWithValidMove() {
        controller.initializeViewOnStart(mockView);

        // Réinitialiser le compteur pour ignorer l'initialisation
        Mockito.reset(mockView);

        // Simuler un coup valide (position initiale valide pour Noir)
        controller.boardActionOnClick(2, 3);

        // Vérifier que le plateau est redessiné après un coup valide
        verify(mockView, times(64)).setCellColor(anyInt(), anyInt(), any());
        verify(mockView, times(64)).removeShapesAtCell(anyInt(), anyInt());

        // Vérifier que les labels sont mis à jour
        verify(mockView, times(1)).updateLabeledElement(eq("currentPlayerLabel"), anyString());
        verify(mockView, times(1)).updateLabeledElement(eq("scoreLabel"), anyString());
    }

    @Test
    public void testBoardActionWithInvalidMove() {
        controller.initializeViewOnStart(mockView);

        // Réinitialiser le compteur
        Mockito.reset(mockView);

        // Simuler un coup invalide
        controller.boardActionOnClick(0, 0);

        // Vérifier que rien n'est appelé pour un coup invalide
        verify(mockView, never()).setCellColor(anyInt(), anyInt(), any());
        verify(mockView, never()).removeShapesAtCell(anyInt(), anyInt());
        verify(mockView, never()).addShapeAtCell(anyInt(), anyInt(), any(), any());
        verify(mockView, never()).updateLabeledElement(anyString(), anyString());
    }

    @Test
    public void testUnknownButton() {
        controller.initializeViewOnStart(mockView);

        // Réinitialiser le compteur
        Mockito.reset(mockView);

        // Bouton inconnu - ne devrait rien faire
        controller.buttonActionOnClick("unknownButton");

        // Vérifier qu'aucune méthode n'est appelée
        verify(mockView, never()).resetBoard();
        verify(mockView, never()).setCellColor(anyInt(), anyInt(), any());
        verify(mockView, never()).removeShapesAtCell(anyInt(), anyInt());
        verify(mockView, never()).addShapeAtCell(anyInt(), anyInt(), any(), any());
        verify(mockView, never()).updateLabeledElement(anyString(), anyString());
    }

    @Test
    public void testGameOverScenario() {
        controller.initializeViewOnStart(mockView);

        // Réinitialiser le compteur
        Mockito.reset(mockView);

        // Pour tester le game over, on simulerait une situation où il n'y a plus de coups valides
        // Ce test serait plus complexe et nécessiterait peut-être un mock de OthelloGame
        // Pour l'instant, on vérifie juste que les méthodes basiques sont appelées

        // Simuler un coup valide
        controller.boardActionOnClick(2, 3);

        // Vérifications basiques
        verify(mockView, times(64)).setCellColor(anyInt(), anyInt(), any());
        verify(mockView, times(64)).removeShapesAtCell(anyInt(), anyInt());
        verify(mockView, atLeastOnce()).updateLabeledElement(eq("currentPlayerLabel"), anyString());
        verify(mockView, atLeastOnce()).updateLabeledElement(eq("scoreLabel"), anyString());
    }
}