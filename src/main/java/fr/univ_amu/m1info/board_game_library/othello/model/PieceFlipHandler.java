package fr.univ_amu.m1info.board_game_library.othello.model;


public class PieceFlipHandler {
    private final OthelloBoard board;

    public PieceFlipHandler(OthelloBoard board) {
        this.board = board;
    }

    public void flipPieces(int row, int column, PlayerColor player) {
        for (Direction direction : Direction.values()) {
            flipInDirection(row, column, direction, player);
        }
    }

    private void flipInDirection(int row, int col, Direction direction, PlayerColor player) {
        int currentRow = row + direction.getRowDelta();
        int currentCol = col + direction.getColumnDelta();
        boolean foundOpponent = false;

        while (board.isInBoard(currentRow, currentCol)) {
            PlayerColor piece = board.getPiece(currentRow, currentCol);

            if (piece == null) {
                return;
            }

            if (piece == player.opposite()) {
                foundOpponent = true;
            } else if (piece == player && foundOpponent) {
                flipPiecesBackward(row, col, currentRow, currentCol, direction, player);
                return;
            } else {
                return;
            }

            currentRow += direction.getRowDelta();
            currentCol += direction.getColumnDelta();
        }
    }

    private void flipPiecesBackward(int startRow, int startCol, int endRow, int endCol,
                                    Direction direction, PlayerColor player) {
        int currentRow = startRow + direction.getRowDelta();
        int currentCol = startCol + direction.getColumnDelta();

        while (currentRow != endRow || currentCol != endCol) {
            board.setPiece(currentRow, currentCol, player);
            currentRow += direction.getRowDelta();
            currentCol += direction.getColumnDelta();
        }
    }
}
