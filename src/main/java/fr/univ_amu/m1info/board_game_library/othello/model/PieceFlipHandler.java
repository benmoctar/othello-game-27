package fr.univ_amu.m1info.board_game_library.othello.model;


public class PieceFlipHandler {
    private static final int[][] DIRECTIONS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1},           {0, 1},
            {1, -1},  {1, 0},  {1, 1}
    };

    private final OthelloBoard board;

    public PieceFlipHandler(OthelloBoard board) {
        this.board = board;
    }

    public void flipPieces(int row, int column, PlayerColor player) {
        for (int[] direction : DIRECTIONS) {
            flipInDirection(row, column, direction[0], direction[1], player);
        }
    }

    private void flipInDirection(int row, int col, int dRow, int dCol, PlayerColor player) {
        int currentRow = row + dRow;
        int currentCol = col + dCol;
        boolean foundOpponent = false;

        while (board.isValidPosition(currentRow, currentCol)) {
            PlayerColor piece = board.getPiece(currentRow, currentCol);

            if (piece == null) {
                return;
            }

            if (piece == player.opposite()) {
                foundOpponent = true;
            } else if (piece == player && foundOpponent) {
                flipPiecesBackward(row, col, currentRow, currentCol, dRow, dCol, player);
                return;
            } else {
                return;
            }

            currentRow += dRow;
            currentCol += dCol;
        }
    }

    private void flipPiecesBackward(int startRow, int startCol, int endRow, int endCol,
                                    int dRow, int dCol, PlayerColor player) {
        int currentRow = startRow + dRow;
        int currentCol = startCol + dCol;

        while (currentRow != endRow || currentCol != endCol) {
            board.setPiece(currentRow, currentCol, player);
            currentRow += dRow;
            currentCol += dCol;
        }
    }
}