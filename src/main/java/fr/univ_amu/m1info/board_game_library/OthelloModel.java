package fr.univ_amu.m1info.board_game_library;

public interface OthelloModel {
    int rows();
    int cols();
    Cell get(int r, int c);
    Player current();
    int count(Player p);
    boolean play(int r, int c);
    void pass();
    void undo();
    void reset();
}
