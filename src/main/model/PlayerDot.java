package model;

import java.util.LinkedList;
import java.util.List;

import java.awt.*;

/*
 * A dot in the game grid meant to represent the player location in the grid
 */
public class PlayerDot {

    public static final int DOT_STARTING_SIZE = 30;

    private int size;
    private Cell playerDot;
    private List<Cell> trail;
    private Color dotColor;

    public PlayerDot(Cell dot, Color c) {
        this.playerDot = dot;
        this.trail = new LinkedList<Cell>();
        this.size = DOT_STARTING_SIZE;
        this.dotColor = c;
    }

    public int getDotX() {
        return playerDot.getCellX(); 
    }

    public int getDotY() {
        return playerDot.getCellY();
    }

    public int getDotSize() {
        return size;  
    }

    public List<Cell> getTrail() {
        return trail;  
    }

    public void setColor(Color c) {
        this.dotColor = c;
    }

    public Color getColor() {
        return dotColor;
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot in left and adds previous location into trail
    public void moveLeft() {
        //stub
    }

    public void moveRight() {

    }

    public void moveUp() {

    }

    public void moveDown() {

    }

}
