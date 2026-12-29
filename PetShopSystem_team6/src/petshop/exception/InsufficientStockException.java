package petshop.exception;

/** Indicates that the requested sale quantity exceeds the available stock. */
public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }
}
