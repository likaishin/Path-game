package model;

// adapted from snake game lab
// adapted from JsonSerializationDemo

/*
 * Represents the grid on which the game is played of size BOARD_COL * BOARD_ROW
 */

import java.awt.Color;

import org.json.JSONObject;

import persistence.Writable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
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


    // EFFECTS: playerDot is at the center of the screen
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

    public void generateRandomTrail(int size) {

    }


    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("playerName", playerName);
        json.put("playerDot", playerDot.toJson());
        return json;
    }
}