package fr.univ_amu.m1info.board_game_library.othello;

import fr.univ_amu.m1info.board_game_library.graphics.JavaFXBoardGameApplicationLauncher;
import fr.univ_amu.m1info.board_game_library.graphics.configuration.BoardGameConfiguration;
import fr.univ_amu.m1info.board_game_library.graphics.configuration.BoardGameDimensions;
import fr.univ_amu.m1info.board_game_library.graphics.configuration.LabeledElementConfiguration;
import fr.univ_amu.m1info.board_game_library.graphics.configuration.LabeledElementKind;
import fr.univ_amu.m1info.board_game_library.othello.controller.OthelloController;

import java.util.List;


public class OthelloApplication {
    private static final int BOARD_SIZE = 8;
    private static final String GAME_TITLE = "Othello Game";

    public static void main(String[] args) {
        BoardGameConfiguration config = createConfiguration();
        OthelloController controller = new OthelloController();

        JavaFXBoardGameApplicationLauncher launcher =
                JavaFXBoardGameApplicationLauncher.getInstance();
        launcher.launchApplication(config, controller);
    }

    private static BoardGameConfiguration createConfiguration() {
        BoardGameDimensions dimensions = new BoardGameDimensions(BOARD_SIZE, BOARD_SIZE);
        List<LabeledElementConfiguration> elements = createMenuElements();

        return new BoardGameConfiguration(GAME_TITLE, dimensions, elements);
    }

    private static List<LabeledElementConfiguration> createMenuElements() {
        return List.of(
                new LabeledElementConfiguration(
                        "Current Player: Black",
                        "currentPlayerLabel",
                        LabeledElementKind.TEXT
                ),
                new LabeledElementConfiguration(
                        "Black: 2 - White: 2",
                        "scoreLabel",
                        LabeledElementKind.TEXT
                ),
                new LabeledElementConfiguration(
                        "New Game",
                        "newGameButton",
                        LabeledElementKind.BUTTON
                ),
                new LabeledElementConfiguration(
                        "Show Moves",
                        "showMovesButton",
                        LabeledElementKind.BUTTON
                )
        );
    }
}
