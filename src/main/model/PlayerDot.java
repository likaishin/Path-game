package model;

import java.util.LinkedList;
import java.util.List;

import org.junit.jupiter.api.ClassOrderer.Random;


/*
 * A dot in the game grid meant to represent the player location in the grid
 */
public class PlayerDot {

    private int size;
    private Cell playerDot;
    private List<Cell> trail;
    private Random dotStartingX;
    private Random dotStartingY;

    public PlayerDot(){
        this.playerDot = null;
        trail = null;
        size = 0;
    }

    public Cell getDotPosition(){
        return playerDot; //stub
    }

    public int getDotSize(){
        return 0;  //stub
    }

    public List<Cell> getTrail(){
        return null;  //stub
    }

    // MODIFIES: this
    // EFFECTS: moves the player dot in the specified direction and adds
    // the previous block the player dot was at into trail
    public void move(){
        //stub
    }




}
