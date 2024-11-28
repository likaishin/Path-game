package model;

// adapted from snake game lab (Snake)

import org.json.JSONObject;

import java.awt.*;

/*
 * A dot in the game grid meant to represent the player location in the grid
 */

public class PlayerDot {

    public static final int DOT_STARTING_SIZE = 30;

    private int size;
    private Cell playerDot;
    private Color dotColor;

    public PlayerDot(Cell dot, Color c) {
        this.playerDot = dot;
        this.size = DOT_STARTING_SIZE;
        this.dotColor = c;
    }

    public int getDotColumn() {
        return playerDot.getColumn(); 
    }

    public int getDotRow() {
        return playerDot.getRow();
    }

    public void setDotRow(int y) {
        playerDot.setRow(y);
    }

    public void setDotColumn(int x) {
        playerDot.setColumn(x);
    }

    public int getDotSize() {
        return size;  
    }

    public Cell getPlayerDotLocation() {
        return playerDot;
    }

    // MODIFIES: this
    // EFFECTS: changes the dot color to the according rgb values 
    public void setColor(int r, int g, int b) {
        this.dotColor = new Color(r, g, b);
        EventLog.getInstance().logEvent(new Event("Changed dot color"));
    }

    public Color getColor() {
        return dotColor;
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot left and adds current location into the trail
    public void moveLeft(GameBoard board) {
        int newCol = playerDot.getColumn() - 1;
        int row = playerDot.getRow();
        if (board.isWithinBounds(newCol, row)) {
            board.addToPlayerTrail(new Cell(newCol, row));
            playerDot.setColumn(newCol);
        }
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot right and adds current location into the trail
    public void moveRight(GameBoard board) {
        int newCol = playerDot.getColumn() + 1;
        int row = playerDot.getRow();
        if (board.isWithinBounds(newCol, row)) {
            board.addToPlayerTrail(new Cell(newCol, row));
            playerDot.setColumn(newCol);
        }
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot up and adds current location into the trail
    public void moveUp(GameBoard board) {
        int newRow = playerDot.getRow() - 1;
        int col = playerDot.getColumn();
        if (board.isWithinBounds(col, newRow)) {
            board.addToPlayerTrail(new Cell(col, newRow));
            playerDot.setRow(newRow);
        }
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot down and adds current location into the trail
    public void moveDown(GameBoard board) {
        int newRow = playerDot.getRow() + 1;
        int col = playerDot.getColumn();
        if (board.isWithinBounds(col, newRow)) {
            board.addToPlayerTrail(new Cell(col, newRow));
            playerDot.setRow(newRow);
        }
    }


    // EFFECTS: returns this PlayerDot as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("size", size);
        json.put("playerDot", playerDot.toJson());
        JSONObject colorJson = new JSONObject();
        colorJson.put("red", dotColor.getRed());
        colorJson.put("green", dotColor.getGreen());
        colorJson.put("blue", dotColor.getBlue());
        json.put("dotColor", colorJson);
        return json;
    }


}
