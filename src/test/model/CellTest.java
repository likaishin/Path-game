package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CellTest {

    private Cell testCell;
    private Cell testCell2;
    private Cell testCell3;
    private Cell testCell4;
    
    @BeforeEach
    void runBefore() {
        testCell = new Cell(10, 5);
        testCell2 = new Cell(10, 5);
        testCell3 = new Cell(10, 4);
        testCell4 = null;
    }

    @Test
    void testConstructor() {
        assertEquals(10, testCell.getColumn());
        assertEquals(5, testCell.getRow());
    }

    @Test
    void testEquals() {
        assertTrue(testCell.equals(testCell));
        assertTrue(testCell.equals(testCell2));
        assertFalse(testCell.equals(testCell3));
    }


}
