package model;

import org.junit.jupiter.api.ClassOrderer.Random;

//Inspired by snake game lab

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
        return x;
    }

    public int getCellY(){
        return y;
    }


}
