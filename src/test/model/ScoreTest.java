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
        assertEquals(0, testScore.getScoreNum());
        assertEquals("Dwight", testScore.getPlayerName());
    }

    @Test
    void testIncreaseScore() {
        testScore.increaseScore(10);
        assertEquals(10, testScore.getScoreNum());
        testScore.increaseScore(5);
        assertEquals(15, testScore.getScoreNum());
    }

}
