package fr.univ_amu.m1info.board_game_library;

import fr.univ_amu.m1info.board_game_library.graphics.*;
import fr.univ_amu.m1info.board_game_library.graphics.configuration.*;

import java.util.List;

public final class OthelloApplication {

    public static void main(String[] args) {
        var config = new BoardGameConfiguration(
                "Othello",
                new BoardGameDimensions(8, 8),
                List.of(
                        new LabeledElementConfiguration("Turn: BLACK", "lblTurn", LabeledElementKind.TEXT),
                        new LabeledElementConfiguration("Score 2–2", "lblScore", LabeledElementKind.TEXT),
                        new LabeledElementConfiguration("New", "btnNew", LabeledElementKind.BUTTON),
                        new LabeledElementConfiguration("Undo", "btnUndo", LabeledElementKind.BUTTON),
                        new LabeledElementConfiguration("Pass", "btnPass", LabeledElementKind.BUTTON)
                )
        );

        var controller = new OthelloController();
        JavaFXBoardGameApplicationLauncher
                .getInstance()
                .launchApplication(config, controller);
    }
}
