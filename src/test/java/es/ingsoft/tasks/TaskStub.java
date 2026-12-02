package es.ingsoft.tasks;

import java.math.BigDecimal;

class TaskStub implements Task {

    private final BigDecimal cost;
    private final int duration;

    TaskStub(String cost, int duration) {
        this.cost = new BigDecimal(cost);
        this.duration = duration;
    }

    @Override
    public BigDecimal costInEuros() {
        return cost;
    }

    @Override
    public int durationInDays() {
        return duration;
    }
}
