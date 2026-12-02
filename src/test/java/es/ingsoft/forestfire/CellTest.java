package es.ingsoft.forestfire;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CellTest {

    private SpyChance chance;
    private Cell cell;

    @BeforeEach
    void setUp() {
        chance = new SpyChance(false);
        cell = new Cell(chance);
    }

    @Test
    void startsEmpty() {
        assertEquals(State.EMPTY, cell.getState());
    }

    @Test
    void emptyGrows() {
        chance.reset(true);
        cell.step(false);
        assertEquals(State.TREE, cell.getState());
        assertEquals(List.of(Cell.PGROWTH), chance.askedProbabilities);
    }

    @Test
    void treeBurnsWithNeighbour() {
        chance.reset(true);
        cell.step(false);
        chance.reset(false);
        cell.step(true);
        assertEquals(State.BURNING, cell.getState());
    }

    @Test
    void fullCycle() {
        chance.reset(true);
        cell.step(false);
        cell.step(false);
        assertEquals(State.BURNING, cell.getState());
        cell.step(false);
        assertEquals(State.EMPTY, cell.getState());
    }
}
