package es.ingsoft.tasks;

import java.math.BigDecimal;

public class Simple implements Task {

    private final BigDecimal euros;
    private final int days;

    public Simple(BigDecimal euros, int days) {
        if (euros == null || euros.signum() < 0) {
            throw new IllegalArgumentException("Cost must be zero or positive");
        }
        if (days < 0) {
            throw new IllegalArgumentException("Duration must be zero or positive");
        }
        this.euros = euros;
        this.days = days;
    }

    @Override
    public BigDecimal costInEuros() {
        return euros;
    }

    @Override
    public int durationInDays() {
        return days;
    }
}
