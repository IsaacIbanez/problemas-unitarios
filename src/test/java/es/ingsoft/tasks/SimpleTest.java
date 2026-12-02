package es.ingsoft.tasks;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SimpleTest {

    @Test
    void costAndDuration() {
        Simple task = new Simple(new BigDecimal("150.75"), 3);
        assertEquals(0, new BigDecimal("150.75").compareTo(task.costInEuros()));
        assertEquals(3, task.durationInDays());
    }

    @Test
    void negativeValues() {
        assertThrows(IllegalArgumentException.class, () -> new Simple(new BigDecimal("-1"), 3));
        assertThrows(IllegalArgumentException.class, () -> new Simple(BigDecimal.TEN, -1));
    }
}
