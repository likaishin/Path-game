package model;

//adapted from snake game lab

/*
 * Represents a singular block on the playing grid
 */
public class Cell {

    public static final int CELL_PIXLES = 50;

    private int cellX;
    private int cellY;

    public Cell(int x, int y) {
        this.cellX = x;
        this.cellY = y;
    }

    public int getCellX() {
        return cellX;
    }

    public int getCellY() {
        return cellY;
    }


}
