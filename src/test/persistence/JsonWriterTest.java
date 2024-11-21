package persistence;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.GameManager;
import model.Leaderboard;
import model.Score;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest {

    private GameManager gameManager;
    private Leaderboard leaderboard;

    @BeforeEach
    void runBefore() {
        gameManager = new GameManager("Player1");
        leaderboard = new Leaderboard();
        leaderboard.addScore(new Score("Player1"));
        leaderboard.addScore(new Score("Player2"));
    }

    @Test
    void testWriteGameboard() {
        try {
            JsonWriter writer = new JsonWriter("./data/testGameManager.json");
            writer.open();
            writer.write(gameManager);
            writer.close();

            JsonReader reader = new JsonReader("./data/testGameManager.json");
            GameManager readGameManager = reader.readGameManager();

            assertEquals("Player1", readGameManager.getGameBoard().getPlayerName());
            assertEquals(3, readGameManager.getGameBoard().getPlayerDot().getDotRow());
            assertEquals(3, readGameManager.getGameBoard().getPlayerDot().getDotColumn());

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
            assertEquals(0, readLeaderboard.getScoreIndex(0).getScoreNum());
            assertEquals("Player2", readLeaderboard.getScoreIndex(1).getPlayerName());
            assertEquals(0, readLeaderboard.getScoreIndex(1).getScoreNum());
            } catch (IOException e) {
                fail("Exception should not have been thrown");
            }
    }
}
