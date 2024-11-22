package persistence;

import org.junit.jupiter.api.Test;
import model.GameManager;

import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            GameManager gameManager = reader.readGameManager();
            fail("IOException expected");
        } catch (IOException e) {
            // expected
        }
    }


}
