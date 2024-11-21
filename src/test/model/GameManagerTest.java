package model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GameManagerTest {

    private GameManager testGameManager;

    @BeforeEach
    void runBefore() {
        testGameManager = new GameManager("Kevin");
    }

    @Test
    void testConstructor() {
        assertEquals(1, testGameManager.getLevel());
        assertTrue(testGameManager.getGameState());
        assertEquals("Kevin", testGameManager.getScore().getPlayerName());
        assertEquals(0, testGameManager.getScore().getScoreNum());
    }

    @Test
    void testGenerateNewLevel() {
        testGameManager.generateNewLevel();
        assertEquals(3, testGameManager.getGameBoard().getGeneratedTrail().size());
    }

    @Test
    void testIsPlayerPathCorrect() {
        testGameManager.getGameBoard().setGeneratedTrail(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5)));
        testGameManager.getGameBoard().getPlayerTrail().addAll(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5)));
        assertTrue(testGameManager.isPlayerPathCorrect());
    }

    @Test
    void testIsPlayerPathCorrectWrong() {
        testGameManager.getGameBoard().setGeneratedTrail(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5)));
        testGameManager.getGameBoard().getPlayerTrail().addAll(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(4, 5) ));
        assertFalse(testGameManager.isPlayerPathCorrect());
    }

    @Test
    void testNextLevelAdvance() {
        testGameManager.getGameBoard().setGeneratedTrail(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5)));
        testGameManager.getGameBoard().getPlayerTrail().addAll(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5)));
        testGameManager.nextLevel();
        assertEquals(2, testGameManager.getLevel());
        assertTrue(testGameManager.getGameState());
    }

    @Test
    void testNextLevelFail() {
        testGameManager.getGameBoard().setGeneratedTrail(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5)));
        testGameManager.getGameBoard().getPlayerTrail().addAll(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(4, 5) ));
        assertEquals(1, testGameManager.getLevel());
        assertFalse(testGameManager.getGameState());
    }

    @Test
    void testResetGame() {
        testGameManager.nextLevel();
        assertEquals(2, testGameManager.getLevel());
        assertTrue(testGameManager.getGameState());
        testGameManager.resetGame();
        assertEquals(1, testGameManager.getLevel());
        assertTrue(testGameManager.getGameState());
        assertEquals(0, testGameManager.getScore().getScoreNum());
        assertNull(testGameManager.getGameBoard().getGeneratedTrail());
    }
}
