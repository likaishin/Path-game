package model;

import java.util.LinkedList;
import java.util.List;


/*
 * A dot in the game grid meant to represent the player location in the grid
 */
public class PlayerDot {

    public static final int DOT_STARTING_SIZE = 30;

    private int size;
    private Cell playerDot;
    private List<Cell> trail;

    public PlayerDot(){
        this.playerDot = new Cell(10, 10);
        this.trail = new LinkedList<Cell>();
        this.size = DOT_STARTING_SIZE;
    }

    public int getDotX(){
        return playerDot.getCellX(); 
    }

    public int getDotY(){
        return playerDot.getCellY();
    }

    public int getDotSize(){
        return size;  
    }

    public List<Cell> getTrail(){
        return trail;  
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot in left and adds previous location into trail
    public void moveLeft(){
        //stub
    }

    public void moveRight(){

    }

    public void moveUp(){

    }

    public void moveDown(){
        
    }

}
