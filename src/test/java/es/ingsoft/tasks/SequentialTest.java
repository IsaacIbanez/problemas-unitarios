package es.ingsoft.tasks;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SequentialTest {

    @Test
    void empty() {
        assertEquals(0, new Sequential().durationInDays());
    }

    @Test
    void durationIsSum() {
        Sequential s = new Sequential();
        s.addSubtask(new TaskStub("1", 3));
        s.addSubtask(new TaskStub("1", 5));
        assertEquals(8, s.durationInDays());
    }

    @Test
    void costIsSum() {
        Sequential s = new Sequential();
        s.addSubtask(new TaskStub("10.00", 1));
        s.addSubtask(new TaskStub("5.50", 1));
        assertEquals(0, new BigDecimal("15.50").compareTo(s.costInEuros()));
    }
}
