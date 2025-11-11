package fr.univ_amu.m1info.board_game_library.othello;

import fr.univ_amu.m1info.board_game_library.graphics.*;
import fr.univ_amu.m1info.board_game_library.graphics.configuration.*;
import fr.univ_amu.m1info.board_game_library.othello.controller.OthelloController;

import java.util.List;

/**
 * Classe principale pour lancer l'application Othello.
 * Point d'entrée du jeu.
 */
public class OthelloApplication {

    public static void main(String[] args) {
        // Configuration du plateau 8x8
        BoardGameDimensions dimensions = new BoardGameDimensions(8, 8);

        // Configuration des éléments de la barre de menu
        List<LabeledElementConfiguration> menuElements = List.of(
                new LabeledElementConfiguration("Score Noir: 2", "score-noir", LabeledElementKind.TEXT),
                new LabeledElementConfiguration("Score Blanc: 2", "score-blanc", LabeledElementKind.TEXT),
                new LabeledElementConfiguration("Tour: Noir", "tour", LabeledElementKind.TEXT),
                new LabeledElementConfiguration("Nouvelle Partie", "btn-new", LabeledElementKind.BUTTON)
        );

        // Configuration complète du jeu
        BoardGameConfiguration configuration = new BoardGameConfiguration(
                "Othello - Équipe 27",
                dimensions,
                menuElements
        );

        // Créer le contrôleur
        BoardGameController controller = new OthelloController();

        // Lancer l'application
        JavaFXBoardGameApplicationLauncher launcher = JavaFXBoardGameApplicationLauncher.getInstance();
        launcher.launchApplication(configuration, controller);
    }
}