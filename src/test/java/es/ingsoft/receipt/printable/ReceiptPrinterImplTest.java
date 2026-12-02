package es.ingsoft.receipt.printable;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptPrinterImplTest {

    @Test
    void completeReceipt() {
        ReceiptPrinterImpl printer = new ReceiptPrinterImpl();
        printer.init();
        printer.addProduct("Milk", 1, new BigDecimal("1.50"));
        printer.addTaxes(new BigDecimal("0.15"));
        printer.print(new BigDecimal("1.65"));

        assertEquals("Acme S.A.\nMilk\t1\t1.50\nTAXES\t0.15\n----------\nTOTAL\t1.65\n",
                printer.getOutput());
    }
}
