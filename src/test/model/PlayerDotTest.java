package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlayerDotTest {

    private PlayerDot testPlayerDot;

    @BeforeEach
    void runBefore(){
        testPlayerDot = new PlayerDot();
    }

    @Test
    void testConstructor(){
        assertTrue(testPlayerDot.getTrail().isEmpty());
        assertEquals(30, testPlayerDot.getDotSize());
        assertEquals(10, testPlayerDot.getDotX());
        assertEquals(10, testPlayerDot.getDotY());
    }
}
