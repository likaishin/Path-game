package persistence;
import org.junit.jupiter.api.Test;
import model.GameBoard;
import java.io.IOException;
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
