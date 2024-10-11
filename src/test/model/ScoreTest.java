package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class ScoreTest {
    private Score testScore;

    @BeforeEach
    void runBefore() {
        testScore = new Score("Dwight");
    }

    @Test
    void testConstructor() {
        assertEquals(0, testScore.getScore());
        assertEquals("Dwight", testScore.getPlayerName());
        assertEquals(1, testScore.getLevel());
    }

    @Test
    void testIncreaseScore() {
        testScore.increaseScore(10);
        assertEquals(10, testScore.getScore());
        testScore.increaseScore(5);
        assertEquals(15, testScore.getScore());
    }

    @Test
    void testIncreaseLevel() {
        testScore.increaseLevel();
        assertEquals(2, testScore.getLevel());
        testScore.increaseLevel();
        assertEquals(3, testScore.getLevel());
    }
}
