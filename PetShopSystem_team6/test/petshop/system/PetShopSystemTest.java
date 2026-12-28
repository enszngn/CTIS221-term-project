package petshop.system;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import petshop.model.Customer;
import petshop.model.Sale;
import petshop.model.Supply;
import petshop.model.Toy;

// TODO: Auto-generated Javadoc
/**
 * The Class PetShopSystemTest.
 */
class PetShopSystemTest {

    /** The system. */
    private PetShopSystem system;
    
    /** The customer. */
    private Customer customer;
    
    /** The toy. */
    private Supply toy;

    /**
     * Sets the up.
     */
    @BeforeEach
    void setUp() {
        system = new PetShopSystem();
        customer = new Customer("Ali", "Yilmaz", "5551234567", "ali@mail.com");
        toy = new Toy("Ball", 50, 10, "Rubber", "Dog");
        system.addCustomer(customer);
        system.addSupply(toy);
    }

    /**
     * Sell supply with valid input.
     */
    @Test
    void sellSupplyWithValidInput() {
        Sale sale = system.sellSupply(customer.getCustomerId(), toy.getSupplyId(), 4);

        assertEquals(200, sale.calculateTotal(), 0.001);
        assertEquals(6, toy.getStock());
        assertEquals(20, customer.getLoyaltyPoints());
    }

    /**
     * Sell supply with invalid input.
     */
    @Test
    void sellSupplyWithInvalidInput() {
        int customerId = customer.getCustomerId();
        int supplyId = toy.getSupplyId();

        assertThrows(IllegalArgumentException.class, () -> system.sellSupply(customerId, supplyId, 0));
        assertThrows(IllegalArgumentException.class, () -> system.sellSupply(-1, supplyId, 1));
        assertThrows(IllegalStateException.class, () -> system.sellSupply(customerId, supplyId, 11));
        assertEquals(10, toy.getStock());
    }
}
