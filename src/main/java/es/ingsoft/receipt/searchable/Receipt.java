package es.ingsoft.receipt.searchable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Receipt {

    private static final BigDecimal HUNDRED = new BigDecimal("100");

    private final ProductsDB productsDB;
    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed = false;

    public Receipt(ProductsDB productsDB) {
        this.productsDB = Objects.requireNonNull(productsDB, "productsDB");
    }

    public void addLine(String productID, int numUnits)
            throws IsClosedException, DoesNotExistException {
        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }
        if (numUnits <= 0) {
            throw new IllegalArgumentException("Number of units must be positive");
        }
        BigDecimal pricePerUnit = productsDB.getPrice(productID);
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
