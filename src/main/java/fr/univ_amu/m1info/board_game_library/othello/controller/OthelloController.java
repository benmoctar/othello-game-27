package fr.univ_amu.m1info.board_game_library.othello.controller;

import fr.univ_amu.m1info.board_game_library.graphics.BoardGameController;
import fr.univ_amu.m1info.board_game_library.graphics.BoardGameView;
import fr.univ_amu.m1info.board_game_library.graphics.Color;
import fr.univ_amu.m1info.board_game_library.graphics.Shape;
import fr.univ_amu.m1info.board_game_library.othello.model.OthelloGame;
import fr.univ_amu.m1info.board_game_library.othello.model.PlayerColor;
import fr.univ_amu.m1info.board_game_library.othello.model.GameResult;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.control.Alert;
import javafx.util.Duration;


public class OthelloController implements BoardGameController {
    private static final String CURRENT_PLAYER_LABEL = "currentPlayerLabel";
    private static final String SCORE_LABEL = "scoreLabel";
    private static final String NEW_GAME_BUTTON = "newGameButton";
    private static final String SHOW_MOVES_BUTTON = "showMovesButton";

    private OthelloGame game;
    private BoardGameView view;

    public OthelloController() {
        this.game = new OthelloGame();
    }

    @Override
    public void initializeViewOnStart(BoardGameView view) {
        this.view = view;
        drawBoard();
        updateStatusLabels();
    }

    @Override
    public void boardActionOnClick(int row, int column) {
        if (game.makeMove(row, column)) {
            drawBoard();
            updateStatusLabels();
            checkGameOver();
        } else {flashInvalidMove(row, column);}
    }

    @Override
    public void buttonActionOnClick(String buttonId) {
        if (NEW_GAME_BUTTON.equals(buttonId)) {
            startNewGame();
        }  else if (SHOW_MOVES_BUTTON.equals(buttonId)) {
            highlightValidMoves();
        }
    }

    private void startNewGame() {
        game = new OthelloGame();
        view.resetBoard();
        drawBoard();
        updateStatusLabels();
    }

    private void drawBoard() {
        for (int row = 0; row < game.getBoardSize(); row++) {
            for (int col = 0; col < game.getBoardSize(); col++) {
                drawCell(row, col);
            }
        }
    }

    private void drawCell(int row, int column) {
        view.setCellColor(row, column, Color.DARKGREEN);
        view.removeShapesAtCell(row, column);

        PlayerColor piece = game.getPieceAt(row, column);
        if (piece != null) {
            Color color = piece == PlayerColor.BLACK ? Color.BLACK : Color.WHITE;
            view.addShapeAtCell(row, column, Shape.CIRCLE, color);
        }
    }

    private void updateStatusLabels() {
        String currentPlayerText = "Current Player: " +
                (game.getCurrentPlayer() == PlayerColor.BLACK ? "Black" : "White");
        view.updateLabeledElement(CURRENT_PLAYER_LABEL, currentPlayerText);

        GameResult result = game.getGameResult();
        String scoreText = "Black: " + result.blackScore() + " - White: " + result.whiteScore();
        view.updateLabeledElement(SCORE_LABEL, scoreText);
    }


    private void checkGameOver() {
        if (!game.hasValidMoves()) {
            GameResult result = game.getGameResult();
            String message = buildGameOverMessage(result);
            view.updateLabeledElement(CURRENT_PLAYER_LABEL, message);

            showGameOverDialog(result);
        }
    }

    private String buildGameOverMessage(GameResult result) {
        if (result.winner() == null) {
            return "Game Over - It's a tie!";
        }
        String winnerName = result.winner() == PlayerColor.BLACK ? "Black" : "White";
        return "Game Over - " + winnerName + " wins!";
    }

    private void flashInvalidMove(int row, int column) {
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, e -> view.setCellColor(row, column, Color.RED)),
                new KeyFrame(Duration.millis(200), e -> view.setCellColor(row, column, Color.DARKGREEN)),
                new KeyFrame(Duration.millis(400), e -> view.setCellColor(row, column, Color.RED)),
                new KeyFrame(Duration.millis(600), e -> view.setCellColor(row, column, Color.DARKGREEN))
        );
        timeline.setCycleCount(1);
        timeline.play();
    }

    private void highlightValidMoves() {
        for (int row = 0; row < game.getBoardSize(); row++) {
            for (int col = 0; col < game.getBoardSize(); col++) {
                if (game.isValidMove(row, col)) {
                    view.setCellColor(row, col, Color.LIGHTGREEN);
                }
            }
        }
    }

    private void showGameOverDialog(GameResult result) {
        String title = "Game Over";
        String content;

        if (result.winner() == null) {
            content = "It's a tie!\nFinal score:\nBlack: " + result.blackScore() +
                    " - White: " + result.whiteScore();
        } else {
            String winnerName = result.winner() == PlayerColor.BLACK ? "Black" : "White";
            content = "Congratulations!\nPlayer " + winnerName + " wins!\n\nFinal score:\nBlack: " +
                    result.blackScore() + " - White: " + result.whiteScore();
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

}