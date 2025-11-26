package fr.univ_amu.m1info.board_game_library;

import fr.univ_amu.m1info.board_game_library.graphics.BoardGameController;
import fr.univ_amu.m1info.board_game_library.graphics.BoardGameView;
import fr.univ_amu.m1info.board_game_library.graphics.Color;
import fr.univ_amu.m1info.board_game_library.graphics.Shape;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import java.util.List;

public class OthelloController implements BoardGameController {

    private static final String ID_TURN  = "lblTurn";
    private static final String ID_SCORE = "lblScore";
    private static final String ID_NEW   = "btnNew";
    private static final String ID_UNDO  = "btnUndo";
    private static final String ID_PASS  = "btnPass";

    private BoardGameView view;

    private final OthelloModelStub board = new OthelloModelStub();
    private String lastTurnText = "Turn: BLACK";

    @Override
    public void initializeViewOnStart(BoardGameView view) {
        this.view = view;
        refreshBoardAndHud();
    }

    @Override
    public void boardActionOnClick(int row, int col) {
        // A — Implémenter le clic utilisateur (version adaptée)
        if (board.isGameOver()) {
            // Partie finie : juste faire clignoter la case
            blinkCell(row, col);
            return;
        }

        if (board.isMoveLegal(row, col, board.current())) {
            // 1. Jouer le coup (logique dans le modèle)
            board.play(row, col);

            // 2. Mettre à jour la vue
            refreshBoardAndHud();

            // 3. Vérifier fin de partie
            if (board.isGameOver()) {
                showGameOverMessage();
            }

        } else {
            // Coup illégal
            blinkCell(row, col);
            showIllegalMoveMessage();
        }
    }

    @Override
    public void buttonActionOnClick(String id) {
        switch (id) {
            case ID_NEW -> {
                board.reset();
                refreshBoardAndHud();
            }
            case ID_UNDO -> {
                board.undo();
                refreshBoardAndHud();
            }
            case ID_PASS -> {
                board.pass();
                refreshBoardAndHud();
                if (board.isGameOver()) {
                    showGameOverMessage();
                }
            }
            default -> {
                // rien
            }
        }
    }

    private void refreshBoardAndHud() {
        drawGrid();
        drawAllPieces();
        showPossibleMoves();
        updateHud();
    }

    private void drawGrid() {
        for (int row = 0; row < board.rows(); row++) {
            for (int col = 0; col < board.cols(); col++) {
                Color base = baseColor(row, col);
                view.setCellColor(row, col, base);
                view.removeShapesAtCell(row, col);
            }
        }
    }

    private Color baseColor(int row, int col) {
        return ((row + col) % 2 == 0) ? Color.DARKGREEN : Color.GREEN;
    }

    private void redrawCell(int row, int col) {
        view.removeShapesAtCell(row, col);
        view.setCellColor(row, col, baseColor(row, col));

        switch (board.get(row, col)) {
            case BLACK -> view.addShapeAtCell(row, col, Shape.CIRCLE, Color.BLACK);
            case WHITE -> view.addShapeAtCell(row, col, Shape.CIRCLE, Color.WHITE);
            case EMPTY -> {
                // rien
            }
        }
    }

    private void drawAllPieces() {
        for (int row = 0; row < board.rows(); row++) {
            for (int col = 0; col < board.cols(); col++) {
                redrawCell(row, col);
            }
        }
    }

    private void showPossibleMoves() {
        if (board.isGameOver()) {
            return; // plus de coups possibles
        }

        List<int[]> moves = board.getLegalMoves(board.current());
        for (int[] pos : moves) {
            int row = pos[0];
            int col = pos[1];
            // On colore la case vide en vert clair pour indiquer un coup possible
            if (board.get(row, col) == Cell.EMPTY) {
                view.setCellColor(row, col, Color.LIGHTGREEN);
            }
        }
    }

    private void updateHud() {
        lastTurnText = "Turn: " + board.current();
        view.updateLabeledElement(ID_TURN, lastTurnText);

        int blackScore = board.count(DiscColor.BLACK);
        int whiteScore = board.count(DiscColor.WHITE);
        view.updateLabeledElement(ID_SCORE, "Score " + blackScore + "–" + whiteScore);
    }

    private void blinkCell(int row, int col) {
        final Duration d = Duration.millis(120);

        Timeline t = new Timeline(
                new KeyFrame(d,            e -> view.setCellColor(row, col, Color.DARKRED)),
                new KeyFrame(d.multiply(2), e -> view.setCellColor(row, col, baseColor(row, col))),
                new KeyFrame(d.multiply(3), e -> view.setCellColor(row, col, Color.DARKRED)),
                new KeyFrame(d.multiply(4), e -> view.setCellColor(row, col, baseColor(row, col))),
                new KeyFrame(d.multiply(5), e -> view.setCellColor(row, col, Color.DARKRED)),
                new KeyFrame(d.multiply(6), e -> view.setCellColor(row, col, baseColor(row, col)))
        );
        t.play();
    }

    private void showIllegalMoveMessage() {
        view.updateLabeledElement(ID_TURN, "🚫 Coup interdit");

        Timeline restore = new Timeline(
                new KeyFrame(Duration.millis(1200),
                        e -> view.updateLabeledElement(ID_TURN, lastTurnText))
        );
        restore.play();
    }

    /**
     * C — Fin de partie : aucun joueur ne peut jouer.
     */
    private void showGameOverMessage() {
        int blackScore = board.count(DiscColor.BLACK);
        int whiteScore = board.count(DiscColor.WHITE);

        String result;
        if (blackScore > whiteScore) {
            result = "BLACK wins";
        } else if (whiteScore > blackScore) {
            result = "WHITE wins";
        } else {
            result = "Draw";
        }

        view.updateLabeledElement(ID_TURN,
                "Game over: " + result + " (" + blackScore + "–" + whiteScore + ")");
    }
}
