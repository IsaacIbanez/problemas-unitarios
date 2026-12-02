package es.ingsoft.receipt.searchable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptTest {

    private Receipt receipt;

    @BeforeEach
    void setUp() {
        ProductsDBFake db = new ProductsDBFake();
        db.addProduct("MILK", "1.25");
        db.addProduct("BREAD", "0.80");
        receipt = new Receipt(db);
    }

    @Test
    void priceFromDatabase() throws Exception {
        receipt.addLine("MILK", 2);
        receipt.addLine("BREAD", 3);
        assertEquals(0, new BigDecimal("4.90").compareTo(receipt.getTotal()));
    }

    @Test
    void productDoesNotExist() {
        assertThrows(DoesNotExistException.class, () -> receipt.addLine("UNKNOWN", 1));
    }

    @Test
    void taxes() throws Exception {
        receipt.addLine("MILK", 8);
        receipt.addTaxes(new BigDecimal("21"));
        assertEquals(0, new BigDecimal("12.10").compareTo(receipt.getTotal()));
    }

    @Test
    void closedReceipt() throws Exception {
        receipt.addTaxes(new BigDecimal("10"));
        assertThrows(IsClosedException.class, () -> receipt.addLine("MILK", 1));
    }
}
