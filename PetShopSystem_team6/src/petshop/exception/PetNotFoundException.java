package petshop.exception;

// Checked exception. Thrown by PetShopSystem.searchPet and adoptPet when there is no pet with the given ID.
public class PetNotFoundException extends Exception {

    // Creates the exception.
    public PetNotFoundException(String msg) {
        super(msg);
    }
}
