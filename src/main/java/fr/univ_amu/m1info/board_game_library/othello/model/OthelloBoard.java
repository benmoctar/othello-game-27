package fr.univ_amu.m1info.board_game_library.othello.model;


public class OthelloBoard {
    private final PlayerColor[][] grid;
    private final int size;

    public OthelloBoard(int size) {
        this.size = size;
        this.grid = new PlayerColor[size][size];
    }

    public void setPiece(int row, int column, PlayerColor color) {
        if (isInBoard(row, column)) {
            grid[row][column] = color;
        }
    }

    public PlayerColor getPiece(int row, int column) {
        if (isInBoard(row, column)) {
            return grid[row][column];
        }
        return null;
    }

    public boolean isInBoard(int row, int column) {
        return row >= 0 && row < size && column >= 0 && column < size;
    }

    public int getSize() {
        return size;
    }

    public int countPieces(PlayerColor color) {
        int count = 0;
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (grid[row][col] == color) {
                    count++;
                }
            }
        }
        return count;
    }
}
