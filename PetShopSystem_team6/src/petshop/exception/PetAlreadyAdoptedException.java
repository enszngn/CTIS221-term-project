package petshop.exception;

/**
 * Custom unchecked exception. It is thrown when a customer tries to adopt a pet
 * that is already adopted.
 */
public class PetAlreadyAdoptedException extends RuntimeException {

    /**
     * Instantiates a new pet already adopted exception.
     *
     * @param message the message shown to the user
     */
    public PetAlreadyAdoptedException(String message) {
        super(message);
    }
}
