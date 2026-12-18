package petshop.exception;

// Checked exception. Thrown by PetShopSystem.adoptPet when the pet is already adopted.
public class PetAlreadyAdoptedException extends Exception {

    // Creates the exception.
    public PetAlreadyAdoptedException(String msg) {
        super(msg);
    }
}
