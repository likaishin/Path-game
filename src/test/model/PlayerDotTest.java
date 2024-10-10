package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerDotTest {

    private PlayerDot testPlayerDot;

    @BeforeEach
    void runBefore(){
        testPlayerDot = new PlayerDot(new Cell(GameBoard.BOARD_COL / 2, GameBoard.BOARD_ROW / 2));
    }

    @Test
    void testConstructor(){
        assertTrue(testPlayerDot.getTrail().isEmpty());
        assertEquals(30, testPlayerDot.getDotSize());
        assertEquals(GameBoard.BOARD_COL / 2, testPlayerDot.getDotX());
        assertEquals(GameBoard.BOARD_ROW / 2, testPlayerDot.getDotY());
    }
}
