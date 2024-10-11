package model;

import java.util.LinkedList;
import java.util.List;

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

    public Score getLeaderboardScore(int x) {
        return leaderboard.get(x);
    }

    // MODIFIES: this
    // EFFECTS: resets the leaderboard making it an empty list of scores
    public void reset() {
        this.leaderboard = new LinkedList<Score>();
    }

}
