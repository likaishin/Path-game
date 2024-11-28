package model;

import java.util.ArrayList;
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
        EventLog.getInstance().logEvent(new Event("Score " + s.getPlayerName() + " with " + s.getScoreNum() + " points added to leaderboard"));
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

    // EFFECTS: Returns a list of scores filtered by the given name 
    public List<Score> filterScoresByName(String name) {
        List<Score> filteredScores = new ArrayList<>();
        for (Score score : leaderboard) {
            if (score.getPlayerName().equalsIgnoreCase(name)) {
                filteredScores.add(score);
            }
        }
        EventLog.getInstance().logEvent(new Event("Filtered leaderboard by " + name));
        return filteredScores;
    }


    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonScores = new JSONArray();
        
        for (Score score : leaderboard) {
            jsonScores.put(score.toJson());
        }

        json.put("scores", jsonScores);
        return json;
    }
}
