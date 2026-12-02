package es.ingsoft.receipt.printable;

import java.math.BigDecimal;

public class ReceiptPrinterImpl implements ReceiptPrinter {

    private final StringBuilder output = new StringBuilder();

    @Override
    public void init() {
        output.setLength(0);
        output.append("Acme S.A.\n");
    }

    @Override
    public void addProduct(String description, int quantity, BigDecimal price) {
        output.append(description).append('\t')
              .append(quantity).append('\t')
              .append(price.toPlainString()).append('\n');
    }

    @Override
    public void addTaxes(BigDecimal taxes) {
        output.append("TAXES\t").append(taxes.toPlainString()).append('\n');
    }

    @Override
    public void print(BigDecimal total) {
        output.append("----------\n");
        output.append("TOTAL\t").append(total.toPlainString()).append('\n');
    }

    @Override
    public String getOutput() {
        return output.toString();
    }
}
