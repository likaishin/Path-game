package model;

import org.json.JSONObject;

import persistence.Writable;

/*
 * The scoreo of the current game being played, also stores the player name
 */

public class Score implements Writable {

    private int score;
    private String playerName;
    private int level;

    public Score(String x) {
        this.score = 0;
        this.playerName = x;
        this.level = 1;
    }

    // MODIFIES: this
    // EFFECTS: increase the score by x
    public void increaseScore(int x) {
        this.score += x;
    }

    public void increaseLevel() {
        this.level++;
    }

    public int getLevel() {
        return level;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int x) {
        this.score = x;
    }

    // EFFECTS: returns this Score as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", playerName);
        json.put("points", score);
        return json;
    }
}
