package fr.univ_amu.m1info;

import fr.univ_amu.m1info.board_game_library.othello.model.PlayerColor;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerColorTest {

    @Test
    public void testOpposite() {
        assertEquals(PlayerColor.WHITE, PlayerColor.BLACK.opposite());
        assertEquals(PlayerColor.BLACK, PlayerColor.WHITE.opposite());
    }
}