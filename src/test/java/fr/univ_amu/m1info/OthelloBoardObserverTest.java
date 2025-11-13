package fr.univ_amu.m1info;

import fr.univ_amu.m1info.board_game_library.*;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoard;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoardObserver;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test de base pour l'interface OthelloBoardObserver.
 */
public class OthelloBoardObserverTest {

    static class DummyObserver implements OthelloBoardObserver {
        boolean called = false;

        @Override
        public void onBoardChanged() {
            called = true;
        }
    }

    @Test
    void testObserverReceivesNotification() {
        OthelloBoard board = new OthelloBoard();
        DummyObserver observer = new DummyObserver();

        board.ajouterObservateur(observer);
        board.reinitialiser();

        assertTrue(observer.called, "L'observateur doit être notifié du changement du plateau");
    }
}
