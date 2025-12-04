package fr.univ_amu.m1info.board_game_library.othello.model;


public class OthelloGame {
    private static final int BOARD_SIZE = 8;
    private final OthelloBoard board;
    private PlayerColor currentPlayer;
    private final MoveValidator moveValidator;
    private final PieceFlipHandler flipHandler;

    public OthelloGame() {
        this.board = new OthelloBoard(BOARD_SIZE);
        this.currentPlayer = PlayerColor.BLACK;
        this.moveValidator = new MoveValidator(board);
        this.flipHandler = new PieceFlipHandler(board);
        initializeBoard();
    }

    private void initializeBoard() {
        int center = BOARD_SIZE / 2;
        board.setPiece(center - 1, center - 1, PlayerColor.WHITE);
        board.setPiece(center, center, PlayerColor.WHITE);
        board.setPiece(center - 1, center, PlayerColor.BLACK);
        board.setPiece(center, center - 1, PlayerColor.BLACK);
    }

    public boolean makeMove(int row, int column) {
        if (!moveValidator.isValidMove(row, column, currentPlayer)) {
            return false;
        }

        board.setPiece(row, column, currentPlayer);
        flipHandler.flipPieces(row, column, currentPlayer);
        switchPlayer();

        if (!hasValidMoves()) {
            switchPlayer();
            if (!hasValidMoves()) {
                return true; // Game over
            }
        }

        return true;
    }
    //public boolean isValidMove(int row, int column) {return moveValidator.isValidMove(row, column, currentPlayer);}
    private void switchPlayer() {
        currentPlayer = currentPlayer.opposite();
    }

    public boolean hasValidMoves() {
        return moveValidator.hasValidMoves(currentPlayer);
    }

    public PlayerColor getCurrentPlayer() {
        return currentPlayer;
    }

    public PlayerColor getPieceAt(int row, int column) {
        return board.getPiece(row, column);
    }

    public int getBoardSize() {
        return BOARD_SIZE;
    }

    public GameResult getGameResult() {
        int blackCount = board.countPieces(PlayerColor.BLACK);
        int whiteCount = board.countPieces(PlayerColor.WHITE);

        if (blackCount > whiteCount) {
            return new GameResult(PlayerColor.BLACK, blackCount, whiteCount);
        } else if (whiteCount > blackCount) {
            return new GameResult(PlayerColor.WHITE, blackCount, whiteCount);
        } else {
            return new GameResult(null, blackCount, whiteCount);
        }
    }
}