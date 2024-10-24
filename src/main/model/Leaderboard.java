package model;

import java.util.LinkedList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;


import persistence.Writable;

/*
 * A list of scores meant to represent a leaderboard with player name and their score
 */

public class Leaderboard implements Writable {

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

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonScores = new JSONArray();  // Create a JSON array for the scores

        // Convert each Score object to JSON and add it to the array
        for (Score score : leaderboard) {
            jsonScores.put(score.toJson());
        }

        // Add the scores array to the JSON object
        json.put("scores", jsonScores);
        return json;
    }
}
