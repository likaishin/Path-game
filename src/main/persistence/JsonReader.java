package persistence;

// adapted from JsonSerializationDemo


import model.GameBoard;
import model.Leaderboard;
import model.Score;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads workroom from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads GameBoard and Leaderboard from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Object[] read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        GameBoard gameBoard = parseGameBoard(jsonObject.getJSONObject("gameBoard"));
        Leaderboard leaderboard = parseLeaderboard(jsonObject.getJSONObject("leaderboard"));
        Score playerScore = getScoreForPlayer(leaderboard, gameBoard.getPlayerName());
        return new Object[] { gameBoard, leaderboard, playerScore };
    }

   // EFFECTS: returns score of a specific player from leaderboard
   private Score getScoreForPlayer(Leaderboard leaderboard, String playerName) {
    for (Score score : leaderboard.getScores()) { 
        if (score.getPlayerName().equals(playerName)) {
            return score;
            }
        }
        return null; 
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses GameBoard from JSON object and returns it
    private GameBoard parseGameBoard(JSONObject jsonObject) {
        String playerName = jsonObject.getString("playerName");
        GameBoard gameBoard = new GameBoard(playerName);
        return gameBoard;
    }

    // EFFECTS: parses leaderboard from JSON object and returns it
    private Leaderboard parseLeaderboard(JSONObject jsonObject) {
        Leaderboard leaderboard = new Leaderboard(); 
        JSONArray jsonArray = jsonObject.getJSONArray("scores");

        for (Object json : jsonArray) {
            JSONObject nextScore = (JSONObject) json;
            addScore(leaderboard, nextScore);
        }

        return leaderboard; 
    }

    private void addScore(Leaderboard leaderboard, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        Score score = new Score(name);
        leaderboard.addScore(score);
    }
}
