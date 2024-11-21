package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerDotTest {

    private PlayerDot testPlayerDot;
    private GameBoard testBoard;

    @BeforeEach
    void runBefore() {
        testPlayerDot = new PlayerDot(new Cell(3, 3), new Color(0,0,0));
        testBoard = new GameBoard("Pam");
    }

    @Test
    void testConstructor() {
        assertTrue(testBoard.getPlayerTrail().isEmpty());
        assertEquals(30, testPlayerDot.getDotSize());
        assertEquals(GameBoard.BOARD_COL / 2, testPlayerDot.getDotColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testPlayerDot.getDotRow());
    }

    @Test
    void testSetColor() {
        assertEquals(new Color(0,0,0), testPlayerDot.getColor());
        testPlayerDot.setColor(100, 100, 100);
        assertEquals(new Color(100, 100, 100), testPlayerDot.getColor());
    }

    @Test
    void testMoveLeft() {
        testPlayerDot.moveLeft(testBoard);
        assertEquals((GameBoard.BOARD_COL / 2) - 1, testPlayerDot.getDotColumn());
        assertEquals(1, testBoard.getPlayerTrail().size());
        assertEquals(GameBoard.BOARD_COL / 2, testBoard.getPlayerTrail().get(0).getColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testBoard.getPlayerTrail().get(0).getRow());
        testPlayerDot.moveLeft(testBoard);
        assertEquals((GameBoard.BOARD_COL / 2) - 2, testPlayerDot.getDotColumn());
        assertEquals(2, testBoard.getPlayerTrail().size());
        assertEquals((GameBoard.BOARD_COL / 2) - 1, testBoard.getPlayerTrail().get(1).getColumn());
        assertEquals((GameBoard.BOARD_ROW / 2), testBoard.getPlayerTrail().get(1).getRow());
        testPlayerDot.moveLeft(testBoard);
        assertEquals(3, testBoard.getPlayerTrail().size());
        testPlayerDot.moveLeft(testBoard);
        assertEquals(3, testBoard.getPlayerTrail().size());
    }

    @Test
    void testMoveRight() {
        testPlayerDot.moveRight(testBoard);
        assertEquals((GameBoard.BOARD_COL / 2) + 1, testPlayerDot.getDotColumn());
        assertEquals(1, testBoard.getPlayerTrail().size());
        assertEquals(GameBoard.BOARD_COL / 2, testBoard.getPlayerTrail().get(0).getColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testBoard.getPlayerTrail().get(0).getRow());
        testPlayerDot.moveRight(testBoard);
        assertEquals((GameBoard.BOARD_COL / 2) + 2, testPlayerDot.getDotColumn());
        assertEquals(2, testBoard.getPlayerTrail().size());
        assertEquals((GameBoard.BOARD_COL / 2) + 1, testBoard.getPlayerTrail().get(1).getColumn());
        assertEquals((GameBoard.BOARD_ROW / 2), testBoard.getPlayerTrail().get(1).getRow());
        testPlayerDot.moveRight(testBoard);
        assertEquals(3, testBoard.getPlayerTrail().size());
        testPlayerDot.moveRight(testBoard);
        assertEquals(3, testBoard.getPlayerTrail().size());
    }

    @Test
    void testMoveUp() {
        testPlayerDot.moveUp(testBoard);
        assertEquals((GameBoard.BOARD_ROW / 2) - 1, testPlayerDot.getDotRow());
        assertEquals(1, testBoard.getPlayerTrail().size());
        assertEquals(GameBoard.BOARD_COL / 2, testBoard.getPlayerTrail().get(0).getColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testBoard.getPlayerTrail().get(0).getRow());
        testPlayerDot.moveUp(testBoard);
        assertEquals((GameBoard.BOARD_ROW / 2) - 2, testPlayerDot.getDotRow());
        assertEquals(2, testBoard.getPlayerTrail().size());
        assertEquals((GameBoard.BOARD_COL / 2), testBoard.getPlayerTrail().get(1).getColumn());
        assertEquals((GameBoard.BOARD_ROW / 2) - 1, testBoard.getPlayerTrail().get(1).getRow());
        testPlayerDot.moveUp(testBoard);
        assertEquals(3, testBoard.getPlayerTrail().size());
        testPlayerDot.moveUp(testBoard);
        assertEquals(3, testBoard.getPlayerTrail().size());
    }

    @Test
    void testMoveDown() {
        testPlayerDot.moveDown(testBoard);
        assertEquals((GameBoard.BOARD_ROW / 2) + 1, testPlayerDot.getDotRow());
        assertEquals(1, testBoard.getPlayerTrail().size());
        assertEquals(GameBoard.BOARD_COL / 2, testBoard.getPlayerTrail().get(0).getColumn());
        assertEquals(GameBoard.BOARD_ROW / 2, testBoard.getPlayerTrail().get(0).getRow());
        testPlayerDot.moveDown(testBoard);
        assertEquals((GameBoard.BOARD_ROW / 2) + 2, testPlayerDot.getDotRow());
        assertEquals(2, testBoard.getPlayerTrail().size());
        assertEquals((GameBoard.BOARD_COL / 2), testBoard.getPlayerTrail().get(1).getColumn());
        assertEquals((GameBoard.BOARD_ROW / 2) + 1, testBoard.getPlayerTrail().get(1).getRow());
        testPlayerDot.moveDown(testBoard);
        assertEquals(3, testBoard.getPlayerTrail().size());
        testPlayerDot.moveDown(testBoard);
        assertEquals(3, testBoard.getPlayerTrail().size());
    }
}
