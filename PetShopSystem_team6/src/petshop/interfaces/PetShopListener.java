package petshop.interfaces;

import petshop.event.PetShopEvent;

public interface PetShopListener {

    void onPetShopEvent(PetShopEvent e);
}
