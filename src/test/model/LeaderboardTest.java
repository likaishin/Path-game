package model;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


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
        assertEquals(playerOne, testLeaderboard.getScoreIndex(0));
        testLeaderboard.addScore(playerTwo);
        assertEquals(2, testLeaderboard.getSize());
        assertEquals(playerTwo, testLeaderboard.getScoreIndex(1));
        List<Score> correct = new LinkedList<Score>();
        correct.add(playerOne);
        correct.add(playerTwo);
        assertEquals(correct, testLeaderboard.getScores());
    }

    @Test
    void testResetLeaderboard() {
        testLeaderboard.addScore(playerOne);
        testLeaderboard.addScore(playerTwo);
        assertEquals(2, testLeaderboard.getSize());
        testLeaderboard.reset();
        assertEquals(0, testLeaderboard.getSize());
    }

    @Test
    void testFilterScoresByName() {
        List<Score> scorelist = new ArrayList<>();
        List<Score> correct = new ArrayList<>();
        scorelist.add(playerOne);
        scorelist.add(playerTwo);
        correct.add(playerOne);
        assertEquals(correct, scorelist.filterScoresByName("Jim"));
    }

}
