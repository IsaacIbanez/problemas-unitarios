package es.ingsoft.sir;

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
    void startsSusceptible() {
        assertEquals(State.SUSCEPTIBLE, cell.getState());
    }

    @Test
    void infectedByNeighbour() {
        cell.step(true);
        assertEquals(State.INFECTED, cell.getState());
    }

    @Test
    void spontaneousInfection() {
        chance.reset(true);
        cell.step(false);
        assertEquals(State.INFECTED, cell.getState());
        assertEquals(List.of(Cell.PINFECT), chance.askedProbabilities);
    }

    @Test
    void recovers() {
        cell.step(true);
        for (int i = 0; i < Cell.RECOVERP; i++) {
            cell.step(false);
        }
        assertEquals(State.RECOVERED, cell.getState());
        chance.reset(true);
        cell.step(true);
        assertEquals(State.RECOVERED, cell.getState());
    }
}
