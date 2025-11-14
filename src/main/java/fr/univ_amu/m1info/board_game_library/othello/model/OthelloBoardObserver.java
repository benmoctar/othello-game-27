package fr.univ_amu.m1info.board_game_library.othello.model;

/**
 Interface définissant un observateur du plateau d'Othello.
 */
public interface OthelloBoardObserver {

    /**
     * Méthode appelée lorsque le plateau de jeu a changé.
     * Les observateurs (généralement la vue) peuvent alors mettre à jour leur affichage.
     */
    void onBoardChanged();
}