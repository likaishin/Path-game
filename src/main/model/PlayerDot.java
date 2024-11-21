package model;

// adapted from snake game lab (Snake)

import java.util.LinkedList;
import java.util.List;

import org.json.JSONObject;

import java.awt.*;

/*
 * A dot in the game grid meant to represent the player location in the grid
 */

public class PlayerDot {

    public static final int DOT_STARTING_SIZE = 30;

    private int size;
    private Cell playerDot;
    private List<Cell> playerTrail;
    private Color dotColor;

    public PlayerDot(Cell dot, Color c) {
        this.playerDot = dot;
        this.playerTrail = new LinkedList<Cell>();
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

    public List<Cell> getTrail() {
        return playerTrail;  
    }

    // MODIFIES: this
    // EFFECTS: changes the dot color to the according rgb values 
    public void setColor(int r, int g, int b) {
        this.dotColor = new Color(r, g, b);
    }

    public Color getColor() {
        return dotColor;
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot left and adds previous location into trail
    public void moveLeft() {
        playerTrail.add(new Cell(playerDot.getColumn(), playerDot.getRow()));
        playerDot = new Cell(playerDot.getColumn() - 1, playerDot.getRow());
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot right and adds previous location into trail
    public void moveRight() {
        playerTrail.add(new Cell(playerDot.getColumn(), playerDot.getRow()));
        playerDot = new Cell(playerDot.getColumn() + 1, playerDot.getRow());
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot up and adds previous location into trail
    public void moveUp() {
        playerTrail.add(new Cell(playerDot.getColumn(), playerDot.getRow()));
        playerDot = new Cell(playerDot.getColumn(), playerDot.getRow() + 1);
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot down and adds previous location into trail
    public void moveDown() {
        playerTrail.add(new Cell(playerDot.getColumn(), playerDot.getRow()));
        playerDot = new Cell(playerDot.getColumn(), playerDot.getRow() - 1);
    }

    // EFFECTS: returns this PlayerDot as a JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("row", playerDot.getRow());
        json.put("column", playerDot.getColumn());
        return json;
    }

}
