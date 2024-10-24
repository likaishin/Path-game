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

public class JsonReaderTest {

@Test
void testReaderNonExistentFile() {
    JsonReader reader = new JsonReader("./data/noSuchFile.json");
    try {
        GameBoard gameboard = reader.readGameBoard();
        fail("IOException expected");
    } catch (IOException e) {
        // Expected, pass the test
    }
}


}
