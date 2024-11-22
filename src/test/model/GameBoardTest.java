package model;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

    @Test
    void testIsWithinBounds() {
        assertTrue(testGameBoard.isWithinBounds(3, 3));
        assertTrue(testGameBoard.isWithinBounds(0, 0));
        assertTrue(testGameBoard.isWithinBounds(6, 6));
        assertFalse(testGameBoard.isWithinBounds(-1, 0));
        assertFalse(testGameBoard.isWithinBounds(-1, -1));
        assertFalse(testGameBoard.isWithinBounds(0, -1));
        assertFalse(testGameBoard.isWithinBounds(7, 6));
        assertFalse(testGameBoard.isWithinBounds(6, 7));
    }

    @Test
    void testGenerateRandomTrail() {
        testGameBoard.generateRandomTrail(10);
        assertEquals(10, testGameBoard.getGeneratedTrail().size());
    }
}
