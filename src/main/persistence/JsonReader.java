package persistence;

import model.Cell;

// adapted from JsonSerializationDemo


import model.GameBoard;
import model.GameManager;
import model.Leaderboard;
import model.PlayerDot;
import model.Score;

import java.awt.Color;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads workroom from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECCTS: reads gamemanager from json
    public GameManager readGameManager() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseGameManager(jsonObject);
    }

    // EFFECTS: reads leaderboard from json
    public Leaderboard readLeaderboard() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseLeaderboard(jsonObject);
    }
    

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses gameManager from JSON object and returns it
    public GameManager parseGameManager(JSONObject jsonObject) {
        String playerName = jsonObject.getJSONObject("gameBoard").getString("playerName");
        GameManager gameManager = new GameManager(playerName);
        gameManager.setLevel(jsonObject.getInt("level"));
        gameManager.setGameState(jsonObject.getBoolean("gameState"));
        gameManager.setGameBoard(parseGameBoard(jsonObject.getJSONObject("gameBoard")));
        gameManager.setScore(parseScore(jsonObject.getJSONObject("score")));
    
        return gameManager;
    }

    // EFFECTS: parses gameboard from JSON object and returns it
    private GameBoard parseGameBoard(JSONObject jsonObject) {
        String playerName = jsonObject.getString("playerName");
        PlayerDot playerDot = parsePlayerDot(jsonObject.getJSONObject("playerDot"));
        List<Cell> generatedTrail = parseTrail(jsonObject.getJSONArray("generatedTrail"));
        List<Cell> playerTrail = parseTrail(jsonObject.getJSONArray("playerTrail"));

        GameBoard gameBoard = new GameBoard(playerName);
        gameBoard.setPlayerDot(playerDot);
        gameBoard.setGeneratedTrail(generatedTrail);
        gameBoard.setPlayerTrail(playerTrail);

        return gameBoard;
    }

    // EFFECTS: parses score from JSON object and returns it
    private Score parseScore(JSONObject jsonObject) {
        String playerName = jsonObject.getString("name");
        int scoreValue = jsonObject.getInt("points");
    
        Score score = new Score(playerName);
        score.setScore(scoreValue);
    
        return score;
    }

    // EFFECTS: parses playerDot from JSON object and returns it
    private PlayerDot parsePlayerDot(JSONObject jsonObject) {
        Cell playerDotCell = parseCell(jsonObject.getJSONObject("playerDot"));
        JSONObject colorJson = jsonObject.getJSONObject("dotColor");
        Color dotColor = new Color(
                colorJson.getInt("red"),
                colorJson.getInt("green"),
                colorJson.getInt("blue"));
    
        return new PlayerDot(playerDotCell, dotColor);
    }

    // EFFECTS: parses cell from JSON object and returns it 
    private Cell parseCell(JSONObject jsonObject) {
        int column = jsonObject.getInt("column");
        int row = jsonObject.getInt("row");
        return new Cell(column, row);
    }

    // EFFECTS: parses trail from JSONArray and returns it
    private List<Cell> parseTrail(JSONArray jsonArray) {
        List<Cell> trail = new ArrayList<>();

        for (Object obj : jsonArray) {
            JSONObject cellJson = (JSONObject) obj;
            trail.add(parseCell(cellJson));
        }

        return trail;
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

    // MODIFIES: this
    // EFFECTS: parses score from JSON object and adds it to leaderboard
    private void addScore(Leaderboard leaderboard, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        int scoreValue = jsonObject.getInt("points");
        Score score = new Score(name);
        score.setScore(scoreValue);
        leaderboard.addScore(score);
    }
}
