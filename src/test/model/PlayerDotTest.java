package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerDotTest {

    private PlayerDot testPlayerDot;

    @BeforeEach
    void runBefore(){
        testPlayerDot = new PlayerDot(new Cell(GameBoard.BOARD_COL / 2, GameBoard.BOARD_ROW / 2), new Color(0,0,0));
    }

    @Test
    void testConstructor(){
        assertTrue(testPlayerDot.getTrail().isEmpty());
        assertEquals(30, testPlayerDot.getDotSize());
        assertEquals(GameBoard.BOARD_COL / 2, testPlayerDot.getDotX());
        assertEquals(GameBoard.BOARD_ROW / 2, testPlayerDot.getDotY());
    }

    @Test
    void testSetColor(){
        assertEquals(new Color(0,0,0), testPlayerDot.getColor());
        testPlayerDot.setColor(new Color(100, 100, 100));
        assertEquals(new Color(100, 100, 100), testPlayerDot.getColor());
    }
}
