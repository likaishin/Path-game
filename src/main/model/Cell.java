package model;

//adapted from snake game lab

/*
 * Represents a singular block on the playing grid
 */
public class Cell{

    public static final int CELL_PIXLES = 50;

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
