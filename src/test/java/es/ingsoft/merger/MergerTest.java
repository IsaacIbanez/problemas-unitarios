package es.ingsoft.merger;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MergerTest {

    private final Merger merger = new Merger();

    @Test
    void emptyLists() {
        assertEquals(List.of(), merger.mergeSorted(List.of(), List.of()));
        assertEquals(List.of(1, 2), merger.mergeSorted(List.of(), List.of(1, 2)));
    }

    @Test
    void interleaved() {
        assertEquals(List.of(1, 2, 3, 4, 5, 6),
                merger.mergeSorted(List.of(1, 3, 5), List.of(2, 4, 6)));
    }

    @Test
    void commonElements() {
        assertEquals(List.of(1, 2, 3, 4, 7, 9),
                merger.mergeSorted(List.of(1, 2, 4, 7), List.of(2, 3, 7, 9)));
    }

    @Test
    void notSorted() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(List.of(3, 1, 2), List.of(1, 2)));
    }

    @Test
    void repeatedElements() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(List.of(1, 1, 2), List.of(3)));
    }
}
