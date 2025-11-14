package fr.univ_amu.m1info.board_game_library;

import fr.univ_amu.m1info.board_game_library.graphics.BoardGameController;
import fr.univ_amu.m1info.board_game_library.graphics.BoardGameView;
import fr.univ_amu.m1info.board_game_library.graphics.Color;
import fr.univ_amu.m1info.board_game_library.graphics.Shape;


import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class OthelloController implements BoardGameController {
    private static final String ID_TURN  = "lblTurn";
    private static final String ID_SCORE = "lblScore";
    private static final String ID_NEW   = "btnNew";
    private static final String ID_UNDO  = "btnUndo";
    private static final String ID_PASS  = "btnPass";

    private BoardGameView view;

    private final OthelloModel model = new OthelloModelStub();

    private String lastTurnText = "Turn: BLACK";

    @Override
    public void initializeViewOnStart(BoardGameView view) {
        this.view = view;
        drawGrid();
        drawAllPieces();
        updateHud();
    }

    @Override
    public void boardActionOnClick(int r, int c) {
        if (model.play(r, c)) {
            drawAllPieces();
            updateHud();
        } else {
            blinkCell(r, c);
            showIllegalMoveMessage();
        }
    }

    @Override
    public void buttonActionOnClick(String id) {
        switch (id) {
            case ID_NEW -> { model.reset(); drawGrid(); drawAllPieces(); updateHud(); }
            case ID_UNDO -> { model.undo(); drawAllPieces(); updateHud(); }
            case ID_PASS -> { model.pass(); updateHud(); }
            default -> {  }
        }
    }


    private void drawGrid() {
        for (int r = 0; r < model.rows(); r++) {
            for (int c = 0; c < model.cols(); c++) {
                var base = baseColor(r, c);
                view.setCellColor(r, c, base);
                view.removeShapesAtCell(r, c);
            }
        }
    }

    private Color baseColor(int r, int c) {
        return ((r + c) % 2 == 0) ? Color.DARKGREEN : Color.GREEN;
    }

    private void redrawCell(int r, int c) {
        view.removeShapesAtCell(r, c);
        view.setCellColor(r, c, baseColor(r, c));

        switch (model.get(r, c)) {
            case BLACK -> view.addShapeAtCell(r, c, Shape.CIRCLE, Color.BLACK);
            case WHITE -> view.addShapeAtCell(r, c, Shape.CIRCLE, Color.WHITE);
            case EMPTY -> { /* rien */ }
        }
    }

    private void drawAllPieces() {
        for (int r = 0; r < model.rows(); r++) {
            for (int c = 0; c < model.cols(); c++) {
                redrawCell(r, c);
            }
        }
    }

    private void updateHud() {
        lastTurnText = "Turn: " + model.current();
        view.updateLabeledElement(ID_TURN, lastTurnText);
        view.updateLabeledElement(
                ID_SCORE,
                "Score " + model.count(Player.BLACK) + "–" + model.count(Player.WHITE)
        );
    }

    private void blinkCell(int r, int c) {
        final Duration d = Duration.millis(120);

        Timeline t = new Timeline(
                new KeyFrame(d,      e -> view.setCellColor(r, c, Color.DARKRED)),
                new KeyFrame(d.multiply(2), e -> view.setCellColor(r, c, baseColor(r, c))),
                new KeyFrame(d.multiply(3), e -> view.setCellColor(r, c, Color.DARKRED)),
                new KeyFrame(d.multiply(4), e -> view.setCellColor(r, c, baseColor(r, c))),
                new KeyFrame(d.multiply(5), e -> view.setCellColor(r, c, Color.DARKRED)),
                new KeyFrame(d.multiply(6), e -> view.setCellColor(r, c, baseColor(r, c)))
        );
        t.play();

    }

    private void showIllegalMoveMessage() {
        view.updateLabeledElement(ID_TURN, "🚫 Coup interdit");

        Timeline restore = new Timeline(
                new KeyFrame(Duration.millis(1200), e -> view.updateLabeledElement(ID_TURN, lastTurnText))
        );
        restore.play();
    }
}
