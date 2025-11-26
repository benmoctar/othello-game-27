package fr.univ_amu.m1info.board_game_library;

public interface OthelloModel {
    int rows();
    int cols();
    Cell get(int row, int col);
    DiscColor current();
    int count(DiscColor side);
    boolean play(int row, int col);
    void pass();
    void undo();
    void reset();
}
