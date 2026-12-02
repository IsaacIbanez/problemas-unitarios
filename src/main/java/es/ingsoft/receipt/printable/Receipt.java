package es.ingsoft.receipt.printable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Receipt {

    private static final BigDecimal HUNDRED = new BigDecimal("100");

    private record Line(String productID, int numUnits) {
    }

    private final ProductsDB productsDB;
    private final ReceiptPrinter printer;
    private final List<Line> lines = new ArrayList<>();
    private BigDecimal subtotal = BigDecimal.ZERO;
    private BigDecimal taxes = BigDecimal.ZERO;
    private boolean closed = false;

    public Receipt(ProductsDB productsDB, ReceiptPrinter printer) {
        this.productsDB = Objects.requireNonNull(productsDB, "productsDB");
        this.printer = Objects.requireNonNull(printer, "printer");
    }

    public void addLine(String productID, int numUnits)
            throws IsClosedException, DoesNotExistException {
        if (closed) {
            throw new IsClosedException("Receipt is closed");
        }
        if (numUnits <= 0) {
            throw new IllegalArgumentException("Number of units must be positive");
        }
        ProductDTO product = productsDB.getProduct(productID);
        subtotal = subtotal.add(product.getPrice().multiply(BigDecimal.valueOf(numUnits)));
        lines.add(new Line(productID, numUnits));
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

    public void printReceipt() throws DoesNotExistException, IsNotClosedException {
        if (!closed) {
            throw new IsNotClosedException("Receipt must be closed before printing");
        }
        List<ProductDTO> products = new ArrayList<>();
        for (Line line : lines) {
            products.add(productsDB.getProduct(line.productID()));
        }

        printer.init();
        for (int i = 0; i < lines.size(); i++) {
            ProductDTO product = products.get(i);
            printer.addProduct(product.getDescription(), lines.get(i).numUnits(), product.getPrice());
        }
        printer.addTaxes(taxes.setScale(2, RoundingMode.HALF_UP));
        printer.print(getTotal());
    }
}
