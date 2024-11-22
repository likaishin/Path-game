package model;

import java.util.Objects;

import org.json.JSONObject;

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

    public void setRow(int x) {
        this.row =  x;
    }

    public void setColumn(int y) {
        this.column = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Check reference equality
        if (o == null || getClass() != o.getClass()) return false; // Type check
        Cell cell = (Cell) o;
        return column == cell.column && row == cell.row; // Logical equality
    }

    // Override hashCode to ensure consistent hashing
    @Override
    public int hashCode() {
        return Objects.hash(column, row);
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("column", column);
        json.put("row", row);
        return json;
    }

    public Cell(JSONObject json) {
        this.column = json.getInt("column");
        this.row = json.getInt("row");
    }
}
