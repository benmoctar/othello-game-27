package fr.univ_amu.m1info;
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

        verify(mockView, times(64)).setCellColor(anyInt(), anyInt(), any());
        verify(mockView, times(64)).removeShapesAtCell(anyInt(), anyInt());

        // Vérifie si les 4 pièces initiales sont dessinées
        verify(mockView, times(4)).addShapeAtCell(anyInt(), anyInt(), any(), any());

        // Vérifie les labels
        verify(mockView, times(1)).updateLabeledElement(eq("currentPlayerLabel"), anyString());
        verify(mockView, times(1)).updateLabeledElement(eq("scoreLabel"), anyString());
    }
    @Test
    public void testNewGameButton() {
        controller.initializeViewOnStart(mockView);
        Mockito.reset(mockView);
        controller.buttonActionOnClick("newGameButton");
        verify(mockView, times(1)).resetBoard();
        verify(mockView, times(64)).setCellColor(anyInt(), anyInt(), any());
        verify(mockView, times(64)).removeShapesAtCell(anyInt(), anyInt());
        verify(mockView, times(4)).addShapeAtCell(anyInt(), anyInt(), any(), any());
        verify(mockView, times(1)).updateLabeledElement(eq("currentPlayerLabel"), anyString());
        verify(mockView, times(1)).updateLabeledElement(eq("scoreLabel"), anyString());
    }

    @Test
    public void testBoardActionWithValidMove() {
        controller.initializeViewOnStart(mockView);
        Mockito.reset(mockView);
        controller.boardActionOnClick(2, 3);
        verify(mockView, times(64)).setCellColor(anyInt(), anyInt(), any());
        verify(mockView, times(64)).removeShapesAtCell(anyInt(), anyInt());
        verify(mockView, times(1)).updateLabeledElement(eq("currentPlayerLabel"), anyString());
        verify(mockView, times(1)).updateLabeledElement(eq("scoreLabel"), anyString());
    }

    @Test
    public void testBoardActionWithInvalidMove() {
        controller.initializeViewOnStart(mockView);
        Mockito.reset(mockView);
        // Simuler un coup invalide (0,0) au debut du jeu ce qui est invalid
        controller.boardActionOnClick(0, 0);
        verify(mockView, never()).setCellColor(anyInt(), anyInt(), any());
        verify(mockView, never()).removeShapesAtCell(anyInt(), anyInt());
        verify(mockView, never()).addShapeAtCell(anyInt(), anyInt(), any(), any());
        verify(mockView, never()).updateLabeledElement(anyString(), anyString());
    }
}