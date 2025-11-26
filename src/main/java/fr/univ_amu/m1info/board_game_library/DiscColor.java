package fr.univ_amu.m1info.board_game_library;

public enum DiscColor {
    BLACK,
    WHITE;

    public DiscColor opposite() {
        return this == BLACK ? WHITE : BLACK;
    }
}
