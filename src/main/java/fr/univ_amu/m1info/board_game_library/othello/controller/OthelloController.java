package fr.univ_amu.m1info.board_game_library.othello.controller;

import fr.univ_amu.m1info.board_game_library.graphics.*;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoard;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloBoardObserver;

/**
 * Contrôleur du jeu Othello.

 */
public class OthelloController implements BoardGameController, OthelloBoardObserver {

    // ========== ATTRIBUTS ==========
    /** Le modèle du jeu (logique métier) */
    private OthelloBoard board;

    /** La vue (interface graphique) */
    private BoardGameView view;

    // ========== CONSTRUCTEUR ==========
    /**
     * Constructeur du contrôleur.
     * Initialise le modèle et s'enregistre comme observateur.
     */
    public OthelloController() {
        this.board = new OthelloBoard();
        this.board.ajouterObservateur(this);
    }

    // ========== INITIALISATION DE LA VUE ==========
    /**
     * Méthode appelée au démarrage de l'application.
     * Initialise l'affichage du plateau.
     */
    @Override
    public void initializeViewOnStart(BoardGameView view) {
        this.view = view;

        // Colorier le plateau en vert
        for (int row = 0; row < OthelloBoard.BOARD_SIZE; row++) {
            for (int col = 0; col < OthelloBoard.BOARD_SIZE; col++) {
                view.setCellColor(row, col, Color.DARKGREEN);
            }
        }

        // Afficher les pions initiaux
        afficherPlateau();

        // Mettre à jour les scores
        mettreAJourScores();
    }

    // ========== GESTION DES ÉVÉNEMENTS UTILISATEUR ==========
    /**
     * Méthode appelée quand l'utilisateur clique sur une case du plateau.
     */
    @Override
    public void boardActionOnClick(int row, int column) {
        // TODO: Implémenter la logique de jeu
        // Pour l'instant, afficher dans la console
        System.out.println("Clic sur la case (" + row + ", " + column + ")");
        System.out.println("Joueur courant: " +
                (board.getJoueurCourant() == OthelloBoard.BLACK ? "NOIR" : "BLANC"));

        // Afficher l'état du plateau dans la console (debug)
        board.afficherPlateau();
    }

    /**
     * Méthode appelée quand l'utilisateur clique sur un bouton.
     */
    @Override
    public void buttonActionOnClick(String buttonId) {
        if ("btn-new".equals(buttonId)) {
            // Nouvelle partie
            board.reinitialiser();
            System.out.println("=== NOUVELLE PARTIE ===");
        }
    }

    // ========== PATTERN OBSERVER ==========
    /**
     * Méthode appelée automatiquement quand le plateau change.
     * Met à jour l'affichage de la vue.
     */
    @Override
    public void onBoardChanged() {
        if (view != null) {
            afficherPlateau();
            mettreAJourScores();
        }
    }

    // ========== MÉTHODES PRIVÉES D'AFFICHAGE ==========
    /**
     * Affiche tous les pions sur le plateau.
     */
    private void afficherPlateau() {
        // Parcourir toutes les cases
        for (int row = 0; row < OthelloBoard.BOARD_SIZE; row++) {
            for (int col = 0; col < OthelloBoard.BOARD_SIZE; col++) {
                // Retirer les anciennes formes
                view.removeShapesAtCell(row, col);

                // Ajouter le pion s'il y en a un
                int piece = board.getPion(row, col);
                if (piece == OthelloBoard.BLACK) {
                    view.addShapeAtCell(row, col, Shape.CIRCLE, Color.BLACK);
                } else if (piece == OthelloBoard.WHITE) {
                    view.addShapeAtCell(row, col, Shape.CIRCLE, Color.WHITE);
                }
            }
        }
    }

    /**
     * Met à jour l'affichage des scores dans la barre de menu.
     */
    private void mettreAJourScores() {
        int scoreNoir = board.compterPions(OthelloBoard.BLACK);
        int scoreBlanc = board.compterPions(OthelloBoard.WHITE);

        view.updateLabeledElement("score-noir", "Score Noir: " + scoreNoir);
        view.updateLabeledElement("score-blanc", "Score Blanc: " + scoreBlanc);

        String joueur = (board.getJoueurCourant() == OthelloBoard.BLACK) ? "Noir" : "Blanc";
        view.updateLabeledElement("tour", "Tour: " + joueur);
    }
}