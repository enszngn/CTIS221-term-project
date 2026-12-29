package petshop.interfaces;

import petshop.event.PetShopEvent;

/** Receives notifications when shop records change. */
public interface PetShopListener {

    /** Receives an event after a successful change to the system. */
    void onPetShopEvent(PetShopEvent e);
}
