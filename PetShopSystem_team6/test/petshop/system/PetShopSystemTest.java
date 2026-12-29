package petshop.system;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import petshop.exception.InsufficientStockException;
import petshop.model.Customer;
import petshop.model.Dog;
import petshop.model.Sale;
import petshop.model.Supply;
import petshop.model.Toy;

class PetShopSystemTest {
    private PetShopSystem system;
    private Customer customer;
    private Supply toy;

    @BeforeEach
    void setUp() {
        system = new PetShopSystem();
        customer = new Customer(101, "Ali", "Yilmaz", "5551234567");
        toy = new Toy(201, "Ball", 50, 10, "Rubber", "Dog");
        system.addCustomer(customer);
        system.addSupply(toy);
    }

    @Test
    void sellSupplyWithValidInput() {
        Sale sale = system.sellSupply(101, toy.getSupplyId(), 4);
        assertEquals(200, sale.calculateTotal(), 0.001);
        assertEquals(6, toy.getStock());
    }

    @Test
    void sellSupplyWithInvalidInput() {
        int supplyId = toy.getSupplyId();
        assertThrows(IllegalArgumentException.class, () -> system.sellSupply(101, supplyId, 0));
        assertThrows(IllegalArgumentException.class, () -> system.sellSupply(-1, supplyId, 1));
        assertThrows(InsufficientStockException.class, () -> system.sellSupply(101, supplyId, 11));
        assertEquals(10, toy.getStock());
    }

    @Test
    void discountUsesStockBeforeSale() {
        Supply t = new Toy(202, "Discount Ball", 100, 21, "Rubber", "Dog");
        system.addSupply(t);
        Sale sale = system.sellSupply(101, t.getSupplyId(), 2);
        assertEquals(180, sale.calculateTotal(), 0.001);
        assertEquals(19, t.getStock());
    }

    @Test
    void duplicateIdsAreRejected() {
        assertFalse(system.addCustomer(new Customer(101, "Ayse", "Kaya", "5551234568")));
        assertTrue(system.addPet(new Dog(5, "Max", 3, "Male", "Mixed", 1000, true, 30)));
        assertFalse(system.addPet(new Dog(5, "Loki", 3, "Male", "Mixed", 1000, true, 30)));
        assertFalse(system.addSupply(new Toy(201, "Another Toy", 50, 10, "Rubber", "Cat")));
        assertThrows(IllegalArgumentException.class, () -> system.addSupply(new Toy(0, "Invalid ID", 10, 2, "Fabric", "Dog")));
    }

    @Test
    void displayPetsBySpecies() {
        system.addPet(new Dog(6, "Max", 3, "Male", "Mixed", 1000, true, 30));
        assertTrue(system.displayPetsBySpecies("Dog").contains("Max"));
        assertFalse(system.displayPetsBySpecies("Cat").contains("Max"));
    }

    @Test
    void petCannotBeAdoptedTwice() {
        Dog dog = new Dog(7, "Max", 8, "Male", "Mixed", 1000, true, 30);
        system.addPet(dog);
        assertEquals(900, system.adoptPet(101, 7).getAdoptionFee(), 0.001);
        assertThrows(IllegalArgumentException.class, () -> system.adoptPet(101, 7));
        assertThrows(IllegalArgumentException.class, () -> system.removePet(7));
    }
}
