package es.ingsoft.receipt.printable;

public interface ProductsDB {
    ProductDTO getProduct(String productID) throws DoesNotExistException;
}
