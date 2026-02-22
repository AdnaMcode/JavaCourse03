package morse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class MorseLogikTest {

    private MorseLogik logic;

        @BeforeEach
        public void setUp() {
            logic = new MorseLogik();
        }

        @Test
        public void testEngelskaTillMorse_EnBokstav() {
            assertEquals(".-", logic.tillMorse("A"));
        }

        @Test
        public void testEngelskaTillMorse_HEJ() {
            assertEquals(".... . .---", logic.tillMorse("HEJ"));
        }

        @Test
        public void testMorseTillEngelska_EnBokstav() {
            assertEquals("A", logic.tillEngelska(".-"));
        }

        @Test
        public void testMorseTillEngelska_HEJ() {
            assertEquals("HEJ", logic.tillEngelska(".... . .---"));
        }

        @Test
        public void testEngelskaTillMorse_MedMellanslag() {
            assertEquals(".... . .-.. .-.. --- / .-- --- .-. .-.. -..", logic.tillMorse("HELLO WORLD"));
        }

        @Test
        public void testFelhantering_OgiltigtTecken() {
            assertThrows(IllegalArgumentException.class, () -> {
                logic.tillMorse("HEJ123");
            });
        }

        @Test
        public void testFelhantering_OkandMorsekod() {
            assertThrows(IllegalArgumentException.class, () -> {
                logic.tillEngelska(".......");
            });
        }
    }
