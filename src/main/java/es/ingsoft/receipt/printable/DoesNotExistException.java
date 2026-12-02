package es.ingsoft.receipt.printable;

public class DoesNotExistException extends Exception {
    public DoesNotExistException(String message) {
        super(message);
    }
}
