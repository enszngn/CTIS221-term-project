package petshop.exception;

public class PetAlreadyAdoptedException extends Exception {

    public PetAlreadyAdoptedException(String msg) {
        super(msg);
    }
}
