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
import java.util.Stack;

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

    public void addToPlayerTrail(Cell cell) {
        playerTrail.add(cell);
    }

    public void clearGeneratedTrail() {
        generatedTrail.clear();
    }

    public void clearPlayerTrail() {
        playerTrail.clear();
    }

    public void setGeneratedTrail(List<Cell> trail) {
        this.generatedTrail = trail;
    }

    public boolean isWithinBounds(int col, int row) {
        return col >= 0 && col < BOARD_COL && row >= 0 && row < BOARD_ROW;
    }

    public void setPlayerDot(PlayerDot pd) {
        playerDot = pd;
    }

    public void setPlayerTrail(List<Cell> pt) {
        playerTrail = pt;
    }

    public void generateRandomTrail(int length) {
        clearGeneratedTrail(); // Clear any previous trail
        List<Cell> newTrail = new ArrayList<>();
        HashSet<Cell> visited = new HashSet<>();
        Stack<Cell> pathStack = new Stack<>();
        
        Random random = new Random();
        Cell start = new Cell(BOARD_COL / 2, BOARD_ROW / 2); // Start from the center
        newTrail.add(start);
        visited.add(start);
        pathStack.push(start);
        
        while (newTrail.size() < length) {
            List<Cell> possibleMoves = getValidMoves(pathStack.peek(), visited);
            
            if (possibleMoves.isEmpty()) {
                // Backtrack if no valid moves are available
                pathStack.pop();
                if (pathStack.isEmpty()) {
                    break; // Exit if there are no more cells to backtrack to
                }
            } else {
                // Choose a random valid move
                Cell next = possibleMoves.get(random.nextInt(possibleMoves.size()));
                newTrail.add(next);
                visited.add(next);
                pathStack.push(next);
            }
        }
    
        // Retry if the path is too short
        if (newTrail.size() < length) {
            System.out.println("Path generation failed, retrying...");
            generateRandomTrail(length);
            return;
        }
    
        setGeneratedTrail(newTrail);
        System.out.println("Generated Trail: " + newTrail); // Debug statement
    }
    
    // EFFECTS: Returns a list of valid moves from the current cell
    private List<Cell> getValidMoves(Cell current, HashSet<Cell> visited) {
        List<Cell> moves = new ArrayList<>();
        int col = current.getColumn();
        int row = current.getRow();
    
        // Check all four directions for valid moves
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
        



    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("playerName", playerName);
        json.put("playerDot", playerDot.toJson());
        json.put("generatedTrail", trailToJson(generatedTrail));
        json.put("playerTrail", trailToJson(playerTrail));
        return json;
    }

    private JSONArray trailToJson(List<Cell> trail) {
        JSONArray jsonArray = new JSONArray();
        for (Cell cell : trail) {
            jsonArray.put(cell.toJson());
        }
        return jsonArray;
    }


}