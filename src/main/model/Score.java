package model;
/*
 * The scoreo of the current game being played, also stores the player name
 */
public class Score {

    private int score;
    private String playerName;

    public Score(String x) {
        this.score = 0;
        this.playerName = x;
    }


    // REQUIRES: x > 0
    // MODIFIES: this
    // EFFECTS: increase the score by x
    public int increaseScore(int x) {
        this.score += x;
        return score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }
}
