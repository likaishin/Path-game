package persistence;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import persistence.JsonReader;
import persistence.JsonWriter;
import model.GameBoard;
import model.Leaderboard;
import model.Score;
import java.io.IOException;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest {

    private GameBoard gameboard;
    private Leaderboard leaderboard;

    @BeforeEach
    void runBefore() {
        gameboard = new GameBoard("Player1");
        leaderboard = new Leaderboard();
        leaderboard.addScore(new Score("Player1"));
        leaderboard.addScore(new Score("Player2"));
    }

    @Test
    void testWriteGameboard() {
    try {
        JsonWriter writer = new JsonWriter("./data/testGameBoard.json");
        writer.open();
        writer.write(gameboard);
        writer.close();

        JsonReader reader = new JsonReader("./data/testGameBoard.json");
        GameBoard readGameBoard = reader.readGameBoard();

        assertEquals(gameboard.getPlayerName(), readGameBoard.getPlayerName());
        assertEquals(gameboard.getPlayerDot().getDotRow(), readGameBoard.getPlayerDot().getDotRow());
        assertEquals(gameboard.getPlayerDot().getDotColumn(), readGameBoard.getPlayerDot().getDotColumn());

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testWriteLeaderboard() {
        try {
        JsonWriter writer = new JsonWriter("./data/testLeaderboard.json");
        writer.open();
        writer.writeLeaderboard(leaderboard);
        writer.close();

        JsonReader reader = new JsonReader("./data/testLeaderboard.json");
        Leaderboard readLeaderboard = reader.readLeaderboard();

        assertEquals(2, readLeaderboard.getSize());
        assertEquals("Player1", readLeaderboard.getScoreIndex(0).getPlayerName());
        assertEquals(0, readLeaderboard.getScoreIndex(0).getScore());
        assertEquals("Player2", readLeaderboard.getScoreIndex(1).getPlayerName());
        assertEquals(0, readLeaderboard.getScoreIndex(1).getScore());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
