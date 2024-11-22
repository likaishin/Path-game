package model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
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
        assertTrue(testGameManager.isGameActive());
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
            new Cell(3, 4), new Cell(3, 5)));
        assertTrue(testGameManager.isPlayerPathCorrect());
    }

    @Test
    void testIsPlayerPathCorrectWrong() {
        testGameManager.getGameBoard().setGeneratedTrail(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5)));
        testGameManager.getGameBoard().getPlayerTrail().addAll(Arrays.asList(
            new Cell(3, 4), new Cell(4, 5)));
        assertFalse(testGameManager.isPlayerPathCorrect());
    }

    @Test
    void testNextLevelAdvance() {
        testGameManager.getGameBoard().setGeneratedTrail(new ArrayList<>(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5))));
        testGameManager.getGameBoard().getPlayerTrail().addAll(new ArrayList<>(Arrays.asList(
            new Cell(3, 4), new Cell(3, 5))));
            testGameManager.checkTrailLength();
        testGameManager.nextLevel();
        assertEquals(2, testGameManager.getLevel());
        assertTrue(testGameManager.isGameActive());
    }

    @Test
    void testNextLevelFail() {
        testGameManager.getGameBoard().setGeneratedTrail(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5)));
        testGameManager.getGameBoard().getPlayerTrail().addAll(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(4, 5)));
        testGameManager.nextLevel();
        assertEquals(1, testGameManager.getLevel());
        assertFalse(testGameManager.isGameActive());
    }

    @Test
    void testResetGame() {
        testGameManager.getGameBoard().setGeneratedTrail(new ArrayList<>(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5))));
        testGameManager.getGameBoard().getPlayerTrail().addAll(new ArrayList<>(Arrays.asList(
            new Cell(3, 4), new Cell(3, 5))));
        testGameManager.nextLevel();
        assertEquals(2, testGameManager.getLevel());
        assertTrue(testGameManager.isGameActive());
        testGameManager.resetGame();
        assertEquals(1, testGameManager.getLevel());
        assertTrue(testGameManager.isGameActive());
        assertEquals(0, testGameManager.getScore().getScoreNum());
    }

    @Test
    void testCheckTrailLength() {
        testGameManager.getGameBoard().setGeneratedTrail(new ArrayList<>(Arrays.asList(
            new Cell(3, 3), new Cell(3, 4), new Cell(3, 5))));
        testGameManager.getGameBoard().getPlayerTrail().addAll(new ArrayList<>(Arrays.asList(
            new Cell(3, 4), new Cell(3, 5), new Cell(3,6))));
            testGameManager.checkTrailLength();
            assertFalse(testGameManager.isGameActive());
    }
}
