package petshop.exception;

// Unchecked exception. Thrown by Supply.decreaseStock (and so by sellSupply) when the stock is not enough.
public class InsufficientStockException extends RuntimeException {

    // Creates the exception.
    public InsufficientStockException(String msg) {
        super(msg);
    }
}
