package es.ingsoft.tasks;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ParallelTest {

    @Test
    void empty() {
        assertEquals(0, new Parallel().durationInDays());
    }

    @Test
    void durationIsMax() {
        Parallel p = new Parallel();
        p.addSubtask(new TaskStub("1", 3));
        p.addSubtask(new TaskStub("1", 7));
        p.addSubtask(new TaskStub("1", 5));
        assertEquals(7, p.durationInDays());
    }

    @Test
    void costIsSum() {
        Parallel p = new Parallel();
        p.addSubtask(new TaskStub("10.00", 1));
        p.addSubtask(new TaskStub("5.50", 1));
        assertEquals(0, new BigDecimal("15.50").compareTo(p.costInEuros()));
    }
}
