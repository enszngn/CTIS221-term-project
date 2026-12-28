package petshop.interfaces;

import petshop.event.PetShopEvent;

// TODO: Auto-generated Javadoc
/**
 * The listener interface for receiving petShop events.
 * The class that is interested in processing a petShop
 * event implements this interface, and the object created
 * with that class is registered with a component using the
 * component's <code>addPetShopListener</code> method. When
 * the petShop event occurs, that object's appropriate
 * method is invoked.
 *
 * @see PetShopEvent
 */
public interface PetShopListener {

    /**
     * On pet shop event.
     *
     * @param e the e
     */
    void onPetShopEvent(PetShopEvent e);
}
