package es.ingsoft.receipt.printable;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptPrintTest {

    private ProductsDBFake db;
    private SpyReceiptPrinter printer;
    private Receipt receipt;

    @BeforeEach
    void setUp() {
        db = new ProductsDBFake();
        db.addProduct("MILK", "Milk", "1.50");
        db.addProduct("BREAD", "Bread", "0.80");
        printer = new SpyReceiptPrinter();
        receipt = new Receipt(db, printer);
    }

    @Test
    void notClosed() throws Exception {
        receipt.addLine("MILK", 1);
        assertThrows(IsNotClosedException.class, () -> receipt.printReceipt());
        assertTrue(printer.calls.isEmpty());
    }

    @Test
    void printLines() throws Exception {
        receipt.addLine("BREAD", 3);
        receipt.addLine("MILK", 1);
        receipt.addTaxes(new BigDecimal("10"));
        receipt.printReceipt();

        assertEquals(List.of(
                "init()",
                "addProduct(Bread, 3, 0.80)",
                "addProduct(Milk, 1, 1.50)",
                "addTaxes(0.39)",
                "print(4.29)"
        ), printer.calls);
    }

    @Test
    void productRemoved() throws Exception {
        receipt.addLine("MILK", 1);
        receipt.addTaxes(new BigDecimal("10"));
        db.removeProduct("MILK");
        assertThrows(DoesNotExistException.class, () -> receipt.printReceipt());
        assertTrue(printer.calls.isEmpty());
    }
}
