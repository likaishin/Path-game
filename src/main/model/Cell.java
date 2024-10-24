package model;

//adapted from snake game lab (Cell)

/*
 * Represents a singular block on the playing grid
 */

public class Cell {

    public static final int CELL_PIXLES = 10;

    private int column;
    private int row;

    public Cell(int column, int row) {
        this.column = column;
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int x ) {
        this.row =  x;
    }

    public void setColumn(int y) {
        this.column = y;
    }


}
