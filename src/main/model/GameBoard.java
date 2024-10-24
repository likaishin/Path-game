package model;

// adapted from snake game lab
// adapted from JsonSerializationDemo

/*
 * Represents the grid on which the game is played of size BOARD_COL * BOARD_ROW
 */

import java.awt.Color;

import org.json.JSONObject;

import persistence.Writable;

public class GameBoard implements Writable{
    public static final int BOARD_COL = 7;
    public static final int BOARD_ROW = 7;

    private PlayerDot playerDot;
    private Score score;
    private String name;


    // EFFECTS: playerDot is at the center of the screen
    public GameBoard(String x) {
        this.playerDot = new PlayerDot(new Cell(GameBoard.BOARD_COL / 2, GameBoard.BOARD_ROW / 2), new Color(0,0,0));
        this.score = new Score(x);
    }

    public PlayerDot getPlayerDot() {
        return this.playerDot;
    }


    public Score getScore() {
        return this.score;
    }


       @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        return json;
    }
}