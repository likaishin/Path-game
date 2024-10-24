package model;

import java.util.LinkedList;
import java.util.List;

/*
 * A list of scores meant to represent a leaderboard with player name and their score
 */

public class Leaderboard {

    private List<Score> leaderboard;

    public Leaderboard() {
        leaderboard = new LinkedList<Score>();
    }

    public int getSize() {
        return leaderboard.size();
    }

    // MODIFIES: this
    // EFFECTS: adds the score into the leaderboard
    public void addScore(Score s) {
        leaderboard.add(s);
    }

    // EFFECTS: returns the score at the given index
    public Score getScoreIndex(int x) {
        return leaderboard.get(x);
    }

    // EFFECTS: returns leaderboard
    public List<Score> getScores() {
        return leaderboard;
    }

    // MODIFIES: this
    // EFFECTS: resets the leaderboard making it an empty list of scores
    public void reset() {
        this.leaderboard = new LinkedList<Score>();
    }

}
