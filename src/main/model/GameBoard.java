package model;

// adapted from snake game lab
// adapted from JsonSerializationDemo

/*
 * Represents the grid on which the game is played of size BOARD_COL * BOARD_ROW
 */

import java.awt.Color;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

public class GameBoard implements Writable {
    public static final int BOARD_COL = 7;
    public static final int BOARD_ROW = 7;

    private PlayerDot playerDot;
    private Score score;
    private String playerName;
    private List<Cell> generatedTrail;
    private List<Cell> playerTrail;


    public GameBoard(String x) {
        this.playerDot = new PlayerDot(new Cell(GameBoard.BOARD_COL / 2, GameBoard.BOARD_ROW / 2), new Color(0,0,0));
        this.score = new Score(x);
        this.playerName = x;
        this.generatedTrail = new ArrayList<>();
        this.playerTrail = new ArrayList<>();
    }

    public PlayerDot getPlayerDot() {
        return this.playerDot;
    }

    public Score getScore() {
        return this.score;
    }

    public String getPlayerName() {
        return this.playerName;
    }
    
    public List<Cell> getGeneratedTrail() {
        return generatedTrail;
    }

    public List<Cell> getPlayerTrail() {
        return playerTrail;
    }

    // EFFECTS: adds given cell to the playerTrail
    public void addToPlayerTrail(Cell cell) {
        playerTrail.add(cell);
    }

    // EFFECTS: clears generated trail
    public void clearGeneratedTrail() {
        generatedTrail.clear();
    }

    // EFFECTS: clears player trail
    public void clearPlayerTrail() {
        playerTrail.clear();
    }

    public void setGeneratedTrail(List<Cell> trail) {
        this.generatedTrail = trail;
    }

    // EFFECTS: checks whether the cell is within the bounds of the game
    public boolean isWithinBounds(int col, int row) {
        return col >= 0 && col < BOARD_COL && row >= 0 && row < BOARD_ROW;
    }

    public void setPlayerDot(PlayerDot pd) {
        playerDot = pd;
    }

    public void setPlayerTrail(List<Cell> pt) {
        playerTrail = pt;
    }

    // EFFECTS: generates a random valid trail
    public void generateRandomTrail(int length) {
        clearGeneratedTrail();
        List<Cell> newTrail = new ArrayList<>();
        HashSet<Cell> visited = new HashSet<>();
    
        Random random = new Random();
        Cell current = new Cell(BOARD_COL / 2, BOARD_ROW / 2);
        newTrail.add(current);
        visited.add(current);
    
        while (newTrail.size() < length) {
            List<Cell> possibleMoves = getValidMoves(current, visited);
            if (possibleMoves.isEmpty()) {
                generateRandomTrail(length);
                return;
            }
            Cell next = possibleMoves.get(random.nextInt(possibleMoves.size()));
            newTrail.add(next);
            visited.add(next);
            current = next;
        }
        setGeneratedTrail(newTrail);
    }
    
    // EFFECTS: Returns a list of valid moves adjacent to the current cell
    private List<Cell> getValidMoves(Cell current, HashSet<Cell> visited) {
        List<Cell> moves = new ArrayList<>();
        int col = current.getColumn();
        int row = current.getRow();
        if (isWithinBounds(col, row - 1) && !visited.contains(new Cell(col, row - 1))) {
            moves.add(new Cell(col, row - 1));
        }
        if (isWithinBounds(col, row + 1) && !visited.contains(new Cell(col, row + 1))) {
            moves.add(new Cell(col, row + 1));
        }
        if (isWithinBounds(col - 1, row) && !visited.contains(new Cell(col - 1, row))) {
            moves.add(new Cell(col - 1, row));
        }
        if (isWithinBounds(col + 1, row) && !visited.contains(new Cell(col + 1, row))) {
            moves.add(new Cell(col + 1, row));
        }
        return moves;
    }
    
    // EFFECTS: returns GameBoard as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("playerName", playerName);
        json.put("playerDot", playerDot.toJson());
        json.put("generatedTrail", trailToJson(generatedTrail));
        json.put("playerTrail", trailToJson(playerTrail));
        return json;
    }

    // EFFECTS: returns trail as a JSON object
    private JSONArray trailToJson(List<Cell> trail) {
        JSONArray jsonArray = new JSONArray();
        for (Cell cell : trail) {
            jsonArray.put(cell.toJson());
        }
        return jsonArray;
    }


}