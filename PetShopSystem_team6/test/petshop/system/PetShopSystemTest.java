package petshop.system;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import petshop.exception.InsufficientStockException;
import petshop.exception.InvalidInputException;
import petshop.model.Customer;
import petshop.model.Sale;
import petshop.model.Supply;
import petshop.model.Toy;

// JUnit test of one business method: PetShopSystem.sellSupply
class PetShopSystemTest {

    private PetShopSystem system;
    private Customer customer;
    private Supply toy;

    // Runs before each test: one customer and one toy (50 TL, 10 in stock).
    @BeforeEach
    void setUp() throws InvalidInputException {
        system = new PetShopSystem();
        customer = new Customer("Ali", "Yilmaz", "5551234567", "ali@mail.com");
        toy = new Toy("Ball", 50, 10, "Rubber", "Dog");
        system.addCustomer(customer);
        system.addSupply(toy);
    }

    @Test
    void sellSupplyWithValidInput() throws InvalidInputException {
        Sale sale = system.sellSupply(customer.getCustomerId(), toy.getSupplyId(), 4);

        assertEquals(200, sale.calculateTotal(), 0.001);
        assertEquals(6, toy.getStock());
        assertEquals(20, customer.getLoyaltyPoints());
    }

    @Test
    void sellSupplyWithInvalidInput() {
        int customerId = customer.getCustomerId();
        int supplyId = toy.getSupplyId();

        assertThrows(InvalidInputException.class, () -> system.sellSupply(customerId, supplyId, 0));
        assertThrows(InvalidInputException.class, () -> system.sellSupply(-1, supplyId, 1));
        assertThrows(InsufficientStockException.class, () -> system.sellSupply(customerId, supplyId, 11));
        assertEquals(10, toy.getStock()); // nothing was sold
    }
}
