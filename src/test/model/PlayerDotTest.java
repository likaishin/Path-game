package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerDotTest {

    private PlayerDot testPlayerDot;

    @BeforeEach
    void runBefore() {
        testPlayerDot = new PlayerDot(new Cell(GameBoard.BOARD_COL / 2, GameBoard.BOARD_ROW / 2), new Color(0,0,0));
    }

    @Test
    void testConstructor() {
        assertTrue(testPlayerDot.getTrail().isEmpty());
        assertEquals(30, testPlayerDot.getDotSize());
        assertEquals(GameBoard.BOARD_COL / 2, testPlayerDot.getDotColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testPlayerDot.getDotRow());
    }

    @Test
    void testSetColor() {
        assertEquals(new Color(0,0,0), testPlayerDot.getColor());
        testPlayerDot.setColor(new Color(100, 100, 100));
        assertEquals(new Color(100, 100, 100), testPlayerDot.getColor());
    }

    @Test
    void testMoveLeft() {
        testPlayerDot.moveLeft();
        assertEquals((GameBoard.BOARD_COL / 2) - 1, testPlayerDot.getDotColumn());
        assertEquals(1, testPlayerDot.getTrail().size());
        assertEquals(GameBoard.BOARD_COL / 2, testPlayerDot.getTrail().get(0).getColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testPlayerDot.getTrail().get(0).getRow());
        testPlayerDot.moveLeft();
        assertEquals((GameBoard.BOARD_COL / 2) - 2, testPlayerDot.getDotColumn());
        assertEquals(2, testPlayerDot.getTrail().size());
        assertEquals((GameBoard.BOARD_COL / 2) - 1, testPlayerDot.getTrail().get(1).getColumn());
        assertEquals((GameBoard.BOARD_ROW / 2), testPlayerDot.getTrail().get(1).getRow());
    }

    @Test
    void testMoveRight() {
        testPlayerDot.moveRight();
        assertEquals((GameBoard.BOARD_COL / 2) + 1, testPlayerDot.getDotColumn());
        assertEquals(1, testPlayerDot.getTrail().size());
        assertEquals(GameBoard.BOARD_COL / 2, testPlayerDot.getTrail().get(0).getColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testPlayerDot.getTrail().get(0).getRow());
        testPlayerDot.moveRight();
        assertEquals((GameBoard.BOARD_COL / 2) + 2, testPlayerDot.getDotColumn());
        assertEquals(2, testPlayerDot.getTrail().size());
        assertEquals((GameBoard.BOARD_COL / 2) + 1, testPlayerDot.getTrail().get(1).getColumn());
        assertEquals((GameBoard.BOARD_ROW / 2), testPlayerDot.getTrail().get(1).getRow());
    }

    @Test
    void testMoveUp() {
        testPlayerDot.moveUp();
        assertEquals((GameBoard.BOARD_ROW / 2) + 1, testPlayerDot.getDotRow());
        assertEquals(1, testPlayerDot.getTrail().size());
        assertEquals(GameBoard.BOARD_COL / 2, testPlayerDot.getTrail().get(0).getColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testPlayerDot.getTrail().get(0).getRow());
        testPlayerDot.moveUp();
        assertEquals((GameBoard.BOARD_ROW / 2) + 2, testPlayerDot.getDotRow());
        assertEquals(2, testPlayerDot.getTrail().size());
        assertEquals((GameBoard.BOARD_COL / 2), testPlayerDot.getTrail().get(1).getColumn());
        assertEquals((GameBoard.BOARD_ROW / 2) + 1, testPlayerDot.getTrail().get(1).getRow());
    }

    @Test
    void testMoveDown() {
        testPlayerDot.moveDown();
        assertEquals((GameBoard.BOARD_ROW / 2) - 1, testPlayerDot.getDotRow());
        assertEquals(1, testPlayerDot.getTrail().size());
        assertEquals(GameBoard.BOARD_COL / 2, testPlayerDot.getTrail().get(0).getColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testPlayerDot.getTrail().get(0).getRow());
        testPlayerDot.moveDown();
        assertEquals((GameBoard.BOARD_ROW / 2) - 2, testPlayerDot.getDotRow());
        assertEquals(2, testPlayerDot.getTrail().size());
        assertEquals((GameBoard.BOARD_COL / 2), testPlayerDot.getTrail().get(1).getColumn());
        assertEquals((GameBoard.BOARD_ROW / 2) - 1, testPlayerDot.getTrail().get(1).getRow());
    }
}
