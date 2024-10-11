package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.Color;

public class GameBoardTest {

    private GameBoard testGameBoard;

    @BeforeEach
    void runBefore() {
        testGameBoard = new GameBoard("Pam");
    }

    @Test
    void testConstructor() {
        assertEquals("Pam", testGameBoard.getScore().getPlayerName());
        assertEquals(GameBoard.BOARD_COL / 2, testGameBoard.getPlayerDot().getDotColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testGameBoard.getPlayerDot().getDotRow());
        assertEquals(new Color(0,0,0), testGameBoard.getPlayerDot().getColor());
    }

}
