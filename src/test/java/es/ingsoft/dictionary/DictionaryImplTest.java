package es.ingsoft.dictionary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DictionaryImplTest {

    private Dictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = new DictionaryImpl();
    }

    @Test
    void wordNotDefined() {
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("cat"));
    }

    @Test
    void oneDefinition() throws NotDefinedException {
        dictionary.defineWord("cat", "feline animal");
        assertEquals(List.of("feline animal"), dictionary.getDefinitions("cat"));
    }

    @Test
    void severalDefinitions() throws NotDefinedException {
        dictionary.defineWord("bank", "financial institution");
        dictionary.defineWord("bank", "side of a river");
        assertEquals(List.of("financial institution", "side of a river"),
                dictionary.getDefinitions("bank"));
    }

    @Test
    void invalidWord() {
        assertThrows(IllegalArgumentException.class, () -> dictionary.defineWord(null, "x"));
        assertThrows(IllegalArgumentException.class, () -> dictionary.defineWord("", "x"));
    }

    @Test
    void invalidDefinition() {
        assertThrows(IllegalArgumentException.class, () -> dictionary.defineWord("cat", null));
    }
}
