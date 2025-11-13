package fr.univ_amu.m1info;

import fr.univ_amu.m1info.board_game_library.graphics.BoardGameView;
import fr.univ_amu.m1info.board_game_library.graphics.Color;
import fr.univ_amu.m1info.board_game_library.graphics.Shape;
import fr.univ_amu.m1info.board_game_library.othello.controller.OthelloController;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoard;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoardObserver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class OthelloControllerTest {

    // Le contrôleur que nous allons tester
    private OthelloController controller;

    // Le Modèle réel (car le contrôleur interagit fortement avec lui)
    private OthelloBoard board;

    // La Vue est simulée (Mock) car nous ne voulons pas de JavaFX
    private BoardGameView mockView;

    @BeforeEach
    void setUp() {
        // Initialiser les Mocks avant chaque test
        mockView = mock(BoardGameView.class);

        // Créer une nouvelle instance de OthelloBoard (Modèle)
        board = new OthelloBoard();

        // Créer une nouvelle instance du Contrôleur
        controller = new OthelloController();

        // Le contrôleur est initialisé dans le test pour simuler le démarrage
        controller.initializeViewOnStart(mockView);
    }

    // --- TESTS D'INITIALISATION ---

    @Test
    void testControllerInitialisation() {
        // 1. Vérifie que le contrôleur s'est bien enregistré comme observateur
        // Pour cela, nous devons vérifier indirectement en observant le comportement du Board.
        // Si board.notifierObservateurs est appelé, le contrôleur.onBoardChanged sera appelé.

        // Simuler un changement d'état sur un nouveau Board pour s'assurer que l'observateur est bien là.
        // Puisque le board est créé avant le controller, le test direct est complexe.
        // On vérifie une conséquence: la vue est mise à jour immédiatement après l'initialisation.

        // 2. Le contrôleur doit appeler initializeViewOnStart, qui appelle les méthodes de mise à jour.

        // Vérifie que les 64 cases ont été colorées en vert
        verify(mockView, times(OthelloBoard.BOARD_SIZE * OthelloBoard.BOARD_SIZE))
                .setCellColor(anyInt(), anyInt(), eq(Color.DARKGREEN));

        // Vérifie l'affichage initial des 4 pions
        verify(mockView, times(2)).addShapeAtCell(anyInt(), anyInt(), eq(Shape.CIRCLE), eq(Color.BLACK));
        verify(mockView, times(2)).addShapeAtCell(anyInt(), anyInt(), eq(Shape.CIRCLE), eq(Color.WHITE));

        // Vérifie la mise à jour des scores initiaux
        verify(mockView).updateLabeledElement(eq("score-noir"), eq("Score Noir: 2"));
        verify(mockView).updateLabeledElement(eq("score-blanc"), eq("Score Blanc: 2"));
        verify(mockView).updateLabeledElement(eq("tour"), eq("Tour: Noir"));
    }

    // --- TESTS DE GESTION DES ÉVÉNEMENTS UTILISATEUR ---

    @Test
    void testButtonActionOnClick_NewGame() {
        // ARRANGE: Simuler un changement d'état (pour s'assurer qu'il est réinitialisé)
        // Note: Cette partie dépend de l'implémentation interne de OthelloController
        // qui utilise l'instance 'board' créée dans setUp.

        // Simuler un clic sur le bouton "Nouvelle Partie"
        controller.buttonActionOnClick("btn-new");

        // ASSERT:

        // 1. Vérifier que le Modèle a été réinitialisé (doit être Noir)
        assertEquals(OthelloBoard.BLACK, board.getJoueurCourant(), "Le joueur courant doit être Noir après réinitialisation.");
        assertEquals(2, board.compterPions(OthelloBoard.BLACK), "Le score doit être 2/2 après réinitialisation.");

        // 2. Vérifier que la vue a été notifiée/mise à jour
        // La méthode onBoardChanged a été appelée via board.reinitialiser() -> notifierObservateurs().
        // Le contrôleur appelle ensuite afficherPlateau() et mettreAJourScores().

        // On vérifie que les scores sont remis à 2
        verify(mockView, times(2)).updateLabeledElement(eq("score-noir"), eq("Score Noir: 2"));
        verify(mockView, times(2)).updateLabeledElement(eq("score-blanc"), eq("Score Blanc: 2"));
    }

    // Le test pour testBoardActionOnClick(row, column) est difficile
    // car la méthode contient un TODO et ne fait rien de testable pour l'instant.
    // Quand vous implémenterez la logique, il faudrait vérifier :
    // 1. Si le coup est valide, board.jouerCoup() est appelé.
    // 2. board.changerJoueur() est appelé.
    // 3. La vue est mise à jour (via onBoardChanged) avec le nouveau joueur.

    // --- TESTS DU PATTERN OBSERVER (RÉACTION AUX CHANGEMENTS DU MODÈLE) ---

    @Test
    void testOnBoardChanged_UpdatesView() {
        // ARRANGE: Le controller est déjà l'observateur du board.
        // Simuler un changement d'état sur le Modèle directement (sans passer par une méthode du Controller)

        // Uiliser un ArgumentCaptor pour extraire l'observateur que le Controller a ajouté au Board
        ArgumentCaptor<OthelloBoardObserver> captor = ArgumentCaptor.forClass(OthelloBoardObserver.class);

        // Note: Le constructeur du Controller appelle board.ajouterObservateur(this).
        // Nous allons nous assurer que l'instance actuelle de controller est bien l'observateur.

        // Pour simuler un changement du Modèle, nous devons déclencher la notification.
        // Puisque nous avons un Modèle réel, nous pouvons faire un changement d'état direct.

        // Simuler un changement (utilisation de méthodes protégées)
        // Note: Cela nécessite l'utilisation d'une sous-classe ou l'ajustement de la classe Board
        // pour appeler explicitement notifierObservateurs().

        // Alternative plus simple : Appeler onBoardChanged() directement, car c'est la méthode à tester.
        // C'est un test de l'implémentation de l'interface.

        // Activer la mise à jour (simule la notification par le Modèle)
        controller.onBoardChanged();

        // ASSERT: La vue doit être mise à jour
        // Véfier que la vue a été appelée pour redessiner le plateau et les scores.
        verify(mockView, atLeastOnce()).removeShapesAtCell(anyInt(), anyInt());
        verify(mockView, atLeastOnce()).updateLabeledElement(eq("score-noir"), anyString());
        verify(mockView, atLeastOnce()).updateLabeledElement(eq("tour"), anyString());
    }

    /*@Test
    void testAffichagePlateauApresChangement() {
        // ARRANGE: Simuler un changement d'état du Modèle
        // (par exemple, placer un pion en 0,0)

        // Accéder à la logique protégée pour modifier l'état (nécessite une petite modification
        // temporaire ou une classe de test comme dans OthelloBoardTest si on voulait tester
        // la chaîne complète du Modèle -> Contrôleur).

        // Pour ce test, on se contente de vérifier que le contrôleur redessine la vue correctement
        // pour un état donné, en forçant l'appel à onBoardChanged.

        // Simuler l'ajout d'un pion NOIR à la première case vide (0,0) en manipulant l'état
        // Remarque: L'appel à placerPion() déclenche aussi onBoardChanged() via le modèle réel.
        new TestableOthelloBoard(board).testPlacerPion(0, 0, OthelloBoard.BLACK);

        // ASSERT: L'appel à addShapeAtCell(0, 0, ...) pour BLACK doit être vérifié.
        // times(2) car il est appelé une fois à l'initialisation (qui déclenche onBoardChanged)
        // et une autre fois lors du placement.
        verify(mockView, times(2)).addShapeAtCell(eq(0), eq(0), eq(Shape.CIRCLE), eq(Color.BLACK));

        // Le pion initial en (3,4) (BLACK) est redessiné au moins une fois
        verify(mockView, atLeast(1)).addShapeAtCell(eq(3), eq(4), eq(Shape.CIRCLE), eq(Color.BLACK));
    }*/

    // --- CLASSE INTERNE POUR ACCÉDER AU LOGIQUE INTERNE DU BOARD ---
    // (Réutilisée de OthelloBoardTest pour pouvoir manipuler l'état et forcer les tests)
    private class TestableOthelloBoard extends OthelloBoard {
        private final OthelloBoard instance;
        public TestableOthelloBoard(OthelloBoard boardInstance) {
            this.instance = boardInstance;
        }
        public void testPlacerPion(int l, int c, int j) {
            // Utiliser la réflexion ou modifier OthelloBoard pour rendre le plateau accessible
            // L'implémentation directe nécessite soit de modifier OthelloBoard soit d'être dans un même package.
            // Si vous n'êtes pas dans le même package, l'approche la plus simple est d'appeler directement
            // la méthode onBoardChanged() pour tester la réaction du contrôleur à un événement du modèle.

            // Simplification: Modifier le tableau directement et forcer la notification du contrôleur
            try {
                // Utiliser la réflexion pour accéder au champ 'plateau'
                java.lang.reflect.Field plateauField = OthelloBoard.class.getDeclaredField("plateau");
                plateauField.setAccessible(true);
                int[][] plateau = (int[][]) plateauField.get(instance);
                plateau[l][c] = j;

                // Forcer la notification
                controller.onBoardChanged();

            } catch (Exception e) {
                fail("Erreur de manipulation du plateau par réflexion : " + e.getMessage());
            }
        }
    }
}