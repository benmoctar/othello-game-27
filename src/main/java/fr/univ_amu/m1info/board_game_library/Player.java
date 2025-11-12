package fr.univ_amu.m1info.board_game_library;

enum Player { BLACK, WHITE;
    public Player opposite() { return this == BLACK ? WHITE : BLACK; }
}
