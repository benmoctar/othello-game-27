package fr.univ_amu.m1info;
import fr.univ_amu.m1info.board_game_library.graphics.BoardGameView;
import fr.univ_amu.m1info.board_game_library.graphics.Color;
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

        // on Vérifie les labels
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
        try {
            controller.boardActionOnClick(0, 0);
        } catch (Exception e) {
            return;
        }
        verify(mockView, atLeastOnce()).setCellColor(eq(0), eq(0), eq(Color.RED));
        verify(mockView, never()).updateLabeledElement(eq("currentPlayerLabel"), anyString());
    }
    @Test
    public void testShowMovesButton() {
        controller.initializeViewOnStart(mockView);
        Mockito.reset(mockView);
        controller.buttonActionOnClick("showMovesButton");
        // Le coup 2,3 est valide au début pour le joueur BLACK
        verify(mockView, atLeastOnce()).setCellColor(eq(2), eq(3), eq(Color.LIGHTGREEN));
        verify(mockView, atLeastOnce()).setCellColor(eq(3), eq(2), eq(Color.LIGHTGREEN));
    }
}