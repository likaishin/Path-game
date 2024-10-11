package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CellTest {

    private Cell testCell;
    
    @BeforeEach
    void runBefore() {
        testCell = new Cell(10, 5);
    }

    @Test
    void testConstructor() {
        assertEquals(10, testCell.getColumn());
        assertEquals(5, testCell.getRow());
    }


}
