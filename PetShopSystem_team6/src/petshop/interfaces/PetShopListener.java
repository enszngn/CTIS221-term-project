package petshop.interfaces;

import petshop.event.PetShopEvent;

// Listener (callback) interface. PetShopSystem calls it when data is added,
// removed or updated. MainFrame implements it; SaleFrame and AdoptionFrame use it
// as an anonymous class.
public interface PetShopListener {

    // Called by the system after a change.
    // Note: do not add or remove listeners inside this method.
    void onPetShopEvent(PetShopEvent e);
}
