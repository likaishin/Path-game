package model;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class LeaderboardTest {

    private Leaderboard testLeaderboard;
    private Score playerOne;
    private Score playerTwo;
    @BeforeEach
    void runBefore() {
        testLeaderboard = new Leaderboard();
        playerOne = new Score("Jim");
        playerOne.increaseScore(10);
        playerTwo = new Score("Michael");
        playerTwo.increaseScore(20);
    }

    @Test
    void testConstructor() {
        assertEquals(0, testLeaderboard.getSize());
    }

    @Test
    void testAddScore() {
        testLeaderboard.addScore(playerOne);
        assertEquals(1, testLeaderboard.getSize());
        assertEquals(playerOne, testLeaderboard.getLeaderboardScore(0));
        testLeaderboard.addScore(playerTwo);
        assertEquals(2, testLeaderboard.getSize());
        assertEquals(playerTwo, testLeaderboard.getLeaderboardScore(1));
    }

    @Test
    void testResetLeaderboard() {
        testLeaderboard.addScore(playerOne);
        testLeaderboard.addScore(playerTwo);
        assertEquals(2, testLeaderboard.getSize());
        testLeaderboard.reset();
        assertEquals(0, testLeaderboard.getSize());
    }

}
