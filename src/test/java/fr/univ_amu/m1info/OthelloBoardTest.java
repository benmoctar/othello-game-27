package fr.univ_amu.m1info;

import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.Disabled; // Important pour le Sprint 2

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de test unitaire pour OthelloBoard.
 * Objectif : Valider l'initialisation et la cohérence du modèle.
 */
public class OthelloBoardTest {

    private OthelloBoard board;

    /**
     * S'exécute avant chaque test.
     * Garantit que nous travaillons toujours sur un plateau propre
     * et dans son état initial.
     */
    @BeforeEach
    void setUp() {
        board = new OthelloBoard();
    }

    // -----------------------------------------------------------------
    // TÂCHES 1 & 2 : VÉRIFICATION DE L'INITIALISATION
    // -----------------------------------------------------------------

    /**
     * Ce test unique couvre les Tâches 1 et 2.
     * Il vérifie l'état des 4 pions centraux (Tâche 1),
     * la cohérence des scores (Tâche 2),
     * et le joueur courant (Tâche 2).
     */
    @Test
    @DisplayName("Tâches 1 & 2 : Vérification de l'initialisation complète")
    void testInitialisationComplete() {

        // --- Tâche 1 : Vérifier les 4 pions centraux ---
        // Vérifier les pions blancs
        assertEquals(OthelloBoard.WHITE, board.getPion(3, 3), "Case (3,3) doit être BLANCHE.");
        assertEquals(OthelloBoard.WHITE, board.getPion(4, 4), "Case (4,4) doit être BLANCHE.");

        // Vérifier les pions noirs
        assertEquals(OthelloBoard.BLACK, board.getPion(3, 4), "Case (3,4) doit être NOIRE.");
        assertEquals(OthelloBoard.BLACK, board.getPion(4, 3), "Case (4,3) doit être NOIRE.");

        // --- Tâche 2 : Vérifier la cohérence du modèle ---

        // 2a. Vérifier qu'il n'y a pas plus de 4 pions (en comptant tout)
        // Ceci valide aussi implicitement que les 60 autres cases sont EMPTY (Tâche 1)
        assertEquals(2, board.compterPions(OthelloBoard.BLACK), "Score initial Noir doit être 2.");
        assertEquals(2, board.compterPions(OthelloBoard.WHITE), "Score initial Blanc doit être 2.");
        assertEquals(60, board.compterPions(OthelloBoard.EMPTY), "Doit y avoir 60 cases vides.");

        // 2b. Vérifier que le joueur courant est correct
        assertEquals(OthelloBoard.BLACK, board.getJoueurCourant(), "Le joueur initial doit être NOIR (BLACK).");
    }

    /**
     * Test de sécurité vérifiant que getPlateauCopie() renvoie bien
     * une copie défensive et non l'original.
     */
    @Test
    @DisplayName("Test de la copie défensive (getPlateauCopie)")
    void testGetPlateauCopie_Securite() {
        // Obtenir la copie
        int[][] copie = board.getPlateauCopie();

        // Modifier la copie
        copie[0][0] = OthelloBoard.BLACK;

        // Vérifier que l'original n'a pas changé
        assertEquals(OthelloBoard.EMPTY, board.getPion(0, 0),
                "Modifier la copie ne doit pas affecter le plateau original.");
    }


    @Test
    @DisplayName("Test getPion: limites et état initial")
    void testinitialiserPlateau() {

        assertEquals(OthelloBoard.WHITE, board.getPion(3, 3));
        assertEquals(OthelloBoard.BLACK, board.getPion(3, 4));
        assertEquals(OthelloBoard.BLACK, board.getPion(4, 3));
        assertEquals(OthelloBoard.WHITE, board.getPion(4, 4));
        assertEquals(OthelloBoard.EMPTY, board.getPion(0, 0));
        assertEquals(OthelloBoard.EMPTY, board.getPion(2, 2));
    }

    @Test
    void testCompterPions(){
        assertEquals(2, board.compterPions(OthelloBoard.BLACK), "Score initial Noir doit être 2.");
        assertEquals(2, board.compterPions(OthelloBoard.WHITE), "Score initial blanc doit être 2.");
    }
    @Test
    void testGetJoueurCourant(){
        assertEquals(OthelloBoard.BLACK, board.getJoueurCourant(), "joueur initial est noir");
    }
    @Test
    void testChangerJoueur(){
        board.changerJoueur();
        assertEquals(OthelloBoard.WHITE, board.getJoueurCourant(), "joueur initial est blanc");
        board.changerJoueur();
        assertEquals(OthelloBoard.BLACK, board.getJoueurCourant(), "joueur initial est noir");
    }
    @Test
    void testGetPion(){
        assertEquals(OthelloBoard.WHITE, board.getPion(3, 3), "Case (3,3) doit être BLANCHE.");
        assertEquals(OthelloBoard.WHITE, board.getPion(4, 4), "Case (3,3) doit être BLANCHE.");
        assertEquals(OthelloBoard.BLACK, board.getPion(4, 3), "Case (3,3) doit être BLANCHE.");
        assertEquals(OthelloBoard.BLACK, board.getPion(3, 4), "Case (3,3) doit être BLANCHE.");
    }




    // -----------------------------------------------------------------

    // TÂCHE 3 : PRÉPARATION DES TESTS POUR SPRINT 2
    // -----------------------------------------------------------------

    /**
     * Squelette pour tester un coup valide (ex: Noir en (2,4) ou (3,5)).
     * La méthode 'isPlayable' correspond à 'estCoupValide' dans OthelloBoard.
     * Ce test est @Disabled pour ne pas échouer la build du Sprint 1.
     */
   /* @Test
    @Disabled("SPRINT 2: Squelette pour tester un coup valide (isPlayable)")
    void testIsPlayable_MoveValide() {
        // SETUP: Le joueur courant est BLACK (par défaut)

        // ACT: (La méthode n'existe pas encore publiquement)
        // boolean estJouable = board.estCoupValide(2, 4, OthelloBoard.BLACK);

        // ASSERT:
        // assertTrue(estJouable, "Le coup (2,4) devrait être valide pour Noir.");
    }

    /**
     * Squelette pour tester un coup sur une case déjà occupée.
     */
    /*
    @Test
    @Disabled("SPRINT 2: Squelette pour tester un coup sur case occupée")
    void testIsPlayable_CaseDejaOccupee() {
        // SETUP: La case (3,3) est occupée par WHITE

        // ACT:
        // boolean estJouable = board.estCoupValide(3, 3, OthelloBoard.BLACK);

        // ASSERT:
        // assertFalse(estJouable, "Jouer sur une case occupée est invalide.");
    }

    /**
     * Squelette pour tester un coup qui ne retourne aucun pion.
     */
    /*
    @Test
    @Disabled("SPRINT 2: Squelette pour tester un coup sans retournement")
    void testIsPlayable_AucunRetournementPossible() {
        // SETUP: Jouer en (0,0) au début ne retourne rien.

        // ACT:
        // boolean estJouable = board.estCoupValide(0, 0, OthelloBoard.BLACK);

        // ASSERT:
        // assertFalse(estJouable, "Jouer en (0,0) est invalide car sans retournement.");
    }

    /**
     * Squelette pour simuler un plateau partiel complexe
     * (nécessitera d'accéder à 'placerPion' (protected) via une sous-classe
     * de test si la logique est complexe).
     */
    /*
    @Test
    @Disabled("SPRINT 2: Squelette pour simulation de plateau partiel")
    void testIsPlayable_SimulationPlateauComplexe() {
        // SETUP:
        // Pour simuler un état complexe, nous aurons besoin d'appeler
        // 'placerPion()' plusieurs fois.

        // Exemple:
        // board.placerPion(2, 3, OthelloBoard.BLACK);
        // board.placerPion(2, 4, OthelloBoard.BLACK);
        // board.changerJoueur(); // à WHITE

        // ACT:
        // boolean estJouable = board.estCoupValide(X, Y, OthelloBoard.WHITE);

        // ASSERT:
        // ...
    }*/
}