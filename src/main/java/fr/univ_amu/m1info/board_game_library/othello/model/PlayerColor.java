package fr.univ_amu.m1info.board_game_library.othello.model;


public enum PlayerColor {
    BLACK,
    WHITE;

    public PlayerColor opposite() {
        return this == BLACK ? WHITE : BLACK;
    }
}