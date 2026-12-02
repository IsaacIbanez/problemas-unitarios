package es.ingsoft.receipt.basic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void setUp() {
        receipt = new Receipt();
    }

    @Test
    void emptyReceipt() {
        assertEquals(0, BigDecimal.ZERO.compareTo(receipt.getTotal()));
    }

    @Test
    void severalLines() throws IsClosedException {
        receipt.addLine(new BigDecimal("2.50"), 3);
        receipt.addLine(new BigDecimal("1.20"), 2);
        assertEquals(0, new BigDecimal("9.90").compareTo(receipt.getTotal()));
    }

    @Test
    void taxes() throws IsClosedException {
        receipt.addLine(new BigDecimal("50.00"), 2);
        receipt.addTaxes(new BigDecimal("21"));
        assertEquals(0, new BigDecimal("121.00").compareTo(receipt.getTotal()));
    }

    @Test
    void closedReceipt() throws IsClosedException {
        receipt.addTaxes(new BigDecimal("10"));
        assertThrows(IsClosedException.class, () -> receipt.addLine(new BigDecimal("1.00"), 1));
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(new BigDecimal("10")));
    }

    @Test
    void invalidLine() {
        assertThrows(IllegalArgumentException.class, () -> receipt.addLine(new BigDecimal("1.00"), 0));
        assertThrows(IllegalArgumentException.class, () -> receipt.addLine(new BigDecimal("-1"), 1));
    }
}
