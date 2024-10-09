package model;

import org.junit.jupiter.api.ClassOrderer.Random;

/*
 * Represents a singular block on the playing grid
 */
public class Cell{

    private int x;
    private int y;

    public Cell(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getCellX(){
        return x;  //stub
    }

    public int getCellY(){
        return y;  //stub
    }


}
