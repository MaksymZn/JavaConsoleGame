package game.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import game.support.FakeDisplay;
import org.junit.jupiter.api.Test;

/** Ім'я зчитується через GameDisplay, без Scanner і без консолі. */
class PlayerNamePrompterTest {

    @Test
    void blankNameIsRejectedUntilARealNameIsEntered() {
        FakeDisplay display = new FakeDisplay().names("   ", "", "  Бот  ");

        String name = new PlayerNamePrompter(display).prompt();

        assertEquals("Бот", name);
        assertEquals(2, display.invalidNameMessages);
        assertEquals(1, display.welcomes.size());
        assertEquals("Бот", display.welcomes.get(0));
    }

    @Test
    void nameIsTrimmedAndWelcomedOnce() {
        FakeDisplay display = new FakeDisplay().names("  Анна");

        String name = new PlayerNamePrompter(display).prompt();

        assertEquals("Анна", name);
        assertEquals(0, display.invalidNameMessages);
        assertEquals("Анна", display.welcomes.get(0));
    }
}
