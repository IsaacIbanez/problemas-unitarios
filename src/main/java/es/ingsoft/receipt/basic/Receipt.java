package es.ingsoft.receipt.basic;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Receipt {

    private static final BigDecimal HUNDRED = new BigDecimal("100");

    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed = false;

    public void addLine(BigDecimal pricePerUnit, int numUnits) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }
        if (pricePerUnit == null || pricePerUnit.signum() < 0) {
            throw new IllegalArgumentException("Price must be zero or positive");
        }
        if (numUnits <= 0) {
            throw new IllegalArgumentException("Number of units must be positive");
        }
        subtotal = subtotal.add(pricePerUnit.multiply(BigDecimal.valueOf(numUnits)));
    }

    public void addTaxes(BigDecimal percent) throws IsClosedException {
        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }
        if (percent == null || percent.signum() < 0) {
            throw new IllegalArgumentException("Percent must be zero or positive");
        }
        taxes = subtotal.multiply(percent).divide(HUNDRED);
        closed = true;
    }

    public BigDecimal getTotal() {
        return subtotal.add(taxes).setScale(2, RoundingMode.HALF_UP);
    }
}
