package fr.univ_amu.m1info;


import fr.univ_amu.m1info.board_game_library.*;
import fr.univ_amu.m1info.board_game_library.othello.OthelloApplication;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires de la classe OthelloApplication.
 * Le but est seulement de vérifier que la méthode main s'exécute sans erreur,
 * car elle lance l'application graphique JavaFX.
 */
public class OthelloApplicationTest {

    @Test
    void testMainMethodRunsWithoutError() {
        assertDoesNotThrow(() -> OthelloApplication.main(new String[]{}));
    }
}
