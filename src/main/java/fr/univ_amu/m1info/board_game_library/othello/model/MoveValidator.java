package fr.univ_amu.m1info.board_game_library.othello.model;


public class MoveValidator {
    private static final int[][] DIRECTIONS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
    };

    private final OthelloBoard board;

    public MoveValidator(OthelloBoard board) {
        this.board = board;
    }

    public boolean isValidMove(int row, int column, PlayerColor player) {
        if (!board.isEmpty(row, column)) {
            return false;
        }

        for (int[] direction : DIRECTIONS) {
            if (hasFlippablePiecesInDirection(row, column, direction[0], direction[1], player)) {
                return true;
            }
        }

        return false;
    }

    public boolean hasFlippablePiecesInDirection(int row, int col, int dRow, int dCol, PlayerColor player) {
        int currentRow = row + dRow;
        int currentCol = col + dCol;
        boolean foundOpponent = false;

        while (board.isValidPosition(currentRow, currentCol)) {
            PlayerColor piece = board.getPiece(currentRow, currentCol);

            if (piece == null) {
                return false;
            }

            if (piece == player.opposite()) {
                foundOpponent = true;
            } else if (piece == player) {
                return foundOpponent;
            }

            currentRow += dRow;
            currentCol += dCol;
        }

        return false;
    }

    public boolean hasValidMoves(PlayerColor player) {
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (isValidMove(row, col, player)) {
                    return true;
                }
            }
        }
        return false;
    }
}