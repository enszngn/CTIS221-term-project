package petshop.exception;

// Checked exception. Thrown by PetShopSystem when data is not valid (empty name, negative value, unknown customer ...).
public class InvalidInputException extends Exception {

    // Creates the exception.
    public InvalidInputException(String msg) {
        super(msg);
    }
}
