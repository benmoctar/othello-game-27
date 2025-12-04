package fr.univ_amu.m1info.board_game_library.othello.model;


public class MoveValidator {
    private final OthelloBoard board;

    public MoveValidator(OthelloBoard board) {
        this.board = board;
    }

    public boolean isValidMove(int row, int column, PlayerColor player) {
        if (!board.isInBoard(row, column) || board.getPiece(row, column) != null) {
            return false;
        }

        for (Direction direction : Direction.values()) {
            if (hasFlippablePiecesInDirection(row, column, direction, player)) {
                return true;
            }
        }

        return false;
    }

    public boolean hasFlippablePiecesInDirection(int row, int col, Direction direction, PlayerColor player) {
        int currentRow = row + direction.getRowDelta();
        int currentCol = col + direction.getColumnDelta();
        boolean foundOpponent = false;

        while (board.isInBoard(currentRow, currentCol)) {
            PlayerColor piece = board.getPiece(currentRow, currentCol);

            if (piece == null) {
                return false;
            }

            if (piece == player.opposite()) {
                foundOpponent = true;
            } else if (piece == player) {
                return foundOpponent;
            }

            currentRow += direction.getRowDelta();
            currentCol += direction.getColumnDelta();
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
