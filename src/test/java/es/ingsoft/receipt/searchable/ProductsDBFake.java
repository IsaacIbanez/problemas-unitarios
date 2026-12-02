package es.ingsoft.receipt.searchable;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

class ProductsDBFake implements ProductsDB {

    private final Map<String, BigDecimal> prices = new HashMap<>();

    void addProduct(String productID, String price) {
        prices.put(productID, new BigDecimal(price));
    }

    @Override
    public BigDecimal getPrice(String productID) throws DoesNotExistException {
        BigDecimal price = prices.get(productID);
        if (price == null) {
            throw new DoesNotExistException("Product does not exist: " + productID);
        }
        return price;
    }
}
