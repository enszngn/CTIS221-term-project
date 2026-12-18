package petshop.system;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.function.Predicate;

import petshop.event.EventType;
import petshop.event.PetShopEvent;
import petshop.exception.InvalidInputException;
import petshop.exception.PetAlreadyAdoptedException;
import petshop.exception.PetNotFoundException;
import petshop.interfaces.Discountable;
import petshop.interfaces.PetShopListener;
import petshop.model.Adoption;
import petshop.model.Customer;
import petshop.model.Food;
import petshop.model.Pet;
import petshop.model.Sale;
import petshop.model.Supply;
import petshop.util.Report;

// System class. Holds all data (pets, customers, supplies, sales, adoptions)
// and the business logic. The GUI uses only this class.
// When data is added, removed or updated, the registered listeners are notified.
public class PetShopSystem {

    private static final int MAX_CAPACITY = 100;

    private ArrayList<Pet> pets = new ArrayList<>();
    private HashSet<Customer> customers = new HashSet<>();
    private HashMap<Integer, Supply> supplies = new HashMap<>(); // key = supply ID
    private ArrayList<Sale> sales = new ArrayList<>();
    private ArrayList<Adoption> adoptions = new ArrayList<>();
    private ArrayList<PetShopListener> listeners = new ArrayList<>();

    // Creates an empty system with no data and no listeners.
    public PetShopSystem() {
    }

    // ---------- listeners (custom event mechanism) ----------

    // Registers a listener. It will be notified about every add / remove / update.
    // Note: the same listener can be added twice; then it is notified twice.
    public void addListener(PetShopListener l) {
        listeners.add(l);
    }

    // Removes a listener so it is not notified any more.
    // If the listener was never added, nothing happens.
    // Note: if a listener was added twice, only one copy is removed.
    public void removeListener(PetShopListener l) {
        listeners.remove(l);
    }

    // Sends the event to all registered listeners, in the order they were added.
    // Error: if a listener throws an exception, the remaining listeners are not notified.
    // Note: with no listeners, nothing happens.
    private void fireEvent(PetShopEvent e) {
        for (PetShopListener l : listeners) {
            l.onPetShopEvent(e);
        }
    }

    // ---------- add ----------

    // Checks the pet's data and adds it to the shop. Fires PET_ADDED.
    // Error: throws InvalidInputException if the name or breed is empty, or the age
    // or fee is negative. Returns false if the shop is full (MAX_CAPACITY = 100 pets).
    // Note: the same pet object can be added twice (there is no duplicate check).
    // Age 0 and fee 0 are accepted. Adopted pets also count toward the capacity.
    public boolean addPet(Pet pet) throws InvalidInputException {
        if (pet.getName().trim().isEmpty() || pet.getBreed().trim().isEmpty()) {
            throw new InvalidInputException("Name and breed cannot be empty.");
        }
        if (pet.getAge() < 0 || pet.getAdoptionFee() < 0) {
            throw new InvalidInputException("Age and fee cannot be negative.");
        }
        if (pets.size() >= MAX_CAPACITY) {
            return false;
        }
        pets.add(pet);
        fireEvent(new PetShopEvent(EventType.PET_ADDED, pet, "Pet added: " + pet.getName()));
        return true;
    }

    // Checks the supply's data and adds it to the shop. Fires SUPPLY_ADDED.
    // Error: throws InvalidInputException if the name is empty, the price is 0 or
    // negative, or the stock is negative.
    // Note: always returns true when the data is valid. Stock 0 is accepted.
    // If a supply with the same ID exists, it is replaced (normally impossible because IDs are unique).
    public boolean addSupply(Supply supply) throws InvalidInputException {
        if (supply.getName().trim().isEmpty()) {
            throw new InvalidInputException("Name cannot be empty.");
        }
        if (supply.getPrice() <= 0 || supply.getStock() < 0) {
            throw new InvalidInputException("Price must be positive and stock cannot be negative.");
        }
        supplies.put(supply.getSupplyId(), supply);
        fireEvent(new PetShopEvent(EventType.SUPPLY_ADDED, supply, "Supply added: " + supply.getName()));
        return true;
    }

    // Checks the customer's data and adds it to the HashSet. Fires CUSTOMER_ADDED.
    // Error: throws InvalidInputException if both names are empty, the phone is empty,
    // or the e-mail has no '@'. Returns false if a customer with the same e-mail
    // (case is ignored) already exists.
    // Note: only one of first/last name being empty is accepted. The phone is not
    // checked for digits. "@" alone is accepted as an e-mail.
    public boolean addCustomer(Customer customer) throws InvalidInputException {
        if (customer.getFullName().trim().isEmpty() || customer.getPhoneNumber().trim().isEmpty()) {
            throw new InvalidInputException("Name and phone cannot be empty.");
        }
        if (!customer.getEmail().contains("@")) {
            throw new InvalidInputException("E-mail is not valid.");
        }
        if (!customers.add(customer)) {
            return false;
        }
        fireEvent(new PetShopEvent(EventType.CUSTOMER_ADDED, customer, "Customer added: " + customer.getFullName()));
        return true;
    }

    // ---------- delete ----------

    // Removes the pet with the given ID. Fires PET_REMOVED.
    // Returns false if there is no pet with this ID.
    // Note: adopted pets can also be removed; their old adoption records
    // stay in the adoption list.
    public boolean removePet(int id) {
        for (int i = 0; i < pets.size(); i++) {
            if (pets.get(i).getPetId() == id) {
                Pet removed = pets.remove(i);
                fireEvent(new PetShopEvent(EventType.PET_REMOVED, removed, "Pet removed: " + removed.getName()));
                return true;
            }
        }
        return false;
    }

    // Removes the supply with the given ID. Fires SUPPLY_REMOVED.
    // Returns false if there is no supply with this ID.
    // Note: old sales of this supply stay in the sales list and still count in the revenue.
    public boolean removeSupply(int id) {
        Supply removed = supplies.remove(id);
        if (removed == null) {
            return false;
        }
        fireEvent(new PetShopEvent(EventType.SUPPLY_REMOVED, removed, "Supply removed: " + removed.getName()));
        return true;
    }

    // Removes the customer with the given ID.
    // Returns false if there is no customer with this ID.
    // Note: no event is fired (there is no CUSTOMER_REMOVED type). Old sales and
    // adoptions of this customer stay in the lists.
    public boolean removeCustomer(int id) {
        Customer c = searchCustomer(id);
        if (c == null) {
            return false;
        }
        customers.remove(c);
        return true;
    }

    // Adds stock to a supply. Fires STOCK_UPDATED.
    // Error: throws InvalidInputException if the supply does not exist
    // or the amount is 0 or negative.
    public void restockSupply(int id, int amount) throws InvalidInputException {
        Supply s = searchSupply(id);
        if (s == null) {
            throw new InvalidInputException("Supply not found: " + id);
        }
        if (amount <= 0) {
            throw new InvalidInputException("Amount must be positive.");
        }
        s.increaseStock(amount);
        fireEvent(new PetShopEvent(EventType.STOCK_UPDATED, s, s.getName() + " new stock: " + s.getStock()));
    }

    // ---------- search ----------

    // Finds a pet by ID.
    // Error: throws PetNotFoundException if there is no pet with this ID.
    // Note: adopted pets are also found.
    public Pet searchPet(int id) throws PetNotFoundException {
        for (Pet p : pets) {
            if (p.getPetId() == id) {
                return p;
            }
        }
        throw new PetNotFoundException("Pet not found: " + id);
    }

    // Finds a supply by ID.
    // Returns null if not found (unlike searchPet, no exception).
    public Supply searchSupply(int id) {
        return supplies.get(id);
    }

    // Finds a customer by ID.
    // Returns null if not found.
    // Note: it checks every customer one by one with a for loop.
    public Customer searchCustomer(int id) {
        for (Customer c : customers) {
            if (c.getCustomerId() == id) {
                return c;
            }
        }
        return null;
    }

    // Finds pets whose name contains the given text. Case is ignored.
    // Note: an empty text matches all pets. "ar" matches "Karabas".
    // Returns an empty list if nothing matches.
    public ArrayList<Pet> searchPetsByName(String name) {
        return filter(pets, p -> p.getName().toLowerCase().contains(name.toLowerCase()));
    }

    // ---------- sale and adoption ----------

    // Sells a supply to a customer: decreases the stock, saves the sale, gives loyalty
    // points (1 point for each 10 TL) and fires SALE_COMPLETED.
    // Error: throws InvalidInputException if the customer or supply does not exist,
    // the quantity is 0 or negative, or the food is expired. Throws
    // InsufficientStockException (unchecked) if the quantity is more than the stock.
    // In all error cases nothing changes.
    // Note: the quantity can be exactly equal to the stock (the stock becomes 0).
    // The Toy discount is checked after the stock decreases. A total under 10 TL gives 0 points.
    // Food with a wrong date format gives an error.
    public Sale sellSupply(int customerId, int supplyId, int quantity) throws InvalidInputException {
        Customer c = searchCustomer(customerId);
        Supply s = searchSupply(supplyId);
        if (c == null) {
            throw new InvalidInputException("Customer not found: " + customerId);
        }
        if (s == null) {
            throw new InvalidInputException("Supply not found: " + supplyId);
        }
        if (quantity <= 0) {
            throw new InvalidInputException("Quantity must be positive.");
        }
        if (s instanceof Food && ((Food) s).isExpired()) {
            throw new InvalidInputException("Expired food cannot be sold.");
        }

        s.decreaseStock(quantity);
        Sale sale = new Sale(c, s, quantity, LocalDate.now().toString());
        sales.add(sale);
        c.addLoyaltyPoints((int) (sale.calculateTotal() / 10)); // 1 point for each 10 TL
        fireEvent(new PetShopEvent(EventType.SALE_COMPLETED, sale, sale.toString()));
        return sale;
    }

    // A customer adopts a pet: the pet is marked as adopted, an adoption record is
    // saved and PET_ADOPTED is fired.
    // Error: throws InvalidInputException if the customer does not exist,
    // PetNotFoundException if the pet does not exist, PetAlreadyAdoptedException if
    // the pet is already adopted. In all error cases nothing changes.
    // Note: the customer is checked first, so if both are missing you get
    // InvalidInputException. One customer can adopt many pets. Old pets get a discounted fee.
    public Adoption adoptPet(int customerId, int petId)
            throws PetNotFoundException, PetAlreadyAdoptedException, InvalidInputException {
        Customer c = searchCustomer(customerId);
        if (c == null) {
            throw new InvalidInputException("Customer not found: " + customerId);
        }
        Pet p = searchPet(petId);
        if (p.isAdopted()) {
            throw new PetAlreadyAdoptedException(p.getName() + " is already adopted.");
        }

        p.setAdopted(true);
        Adoption a = new Adoption(p, c, LocalDate.now().toString());
        adoptions.add(a);
        fireEvent(new PetShopEvent(EventType.PET_ADOPTED, a, a.toString()));
        return a;
    }

    // ---------- calculations ----------

    // Polymorphism: every available pet and every supply is used as a Discountable,
    // and the ones that get a discount are counted
    // and counts the ones that get a discount. Prices are NOT changed here; the
    // discount is applied when the item is sold or adopted.
    // Note: adopted pets are not counted. Calling it many times gives the same
    // result and does not lower prices again.
    public int applyDiscounts() {
        ArrayList<Discountable> items = new ArrayList<>();
        items.addAll(getAvailablePets());
        items.addAll(supplies.values());

        int count = 0;
        for (Discountable d : items) {
            if (d.discount()) {
                count++;
            }
        }
        return count;
    }

    // Calculates the total value of the supplies in stock (price * stock for each supply).
    // Note: returns 0 if there are no supplies. Supplies with 0 stock add 0.
    public double calculateInventoryValue() {
        double total = 0;
        for (Supply s : supplies.values()) {
            total += s.getInventoryValue();
        }
        return total;
    }

    // Calculates the total money earned: all sale totals + all adoption fees.
    // Note: returns 0 if there are no sales or adoptions. Sales of removed supplies
    // still count.
    public double calculateTotalRevenue() {
        double total = 0;
        for (Sale s : sales) {
            total += s.calculateTotal();
        }
        for (Adoption a : adoptions) {
            total += a.getAdoptionFee();
        }
        return total;
    }

    // Calculates the monthly care cost of all pets that are not adopted yet.
    // Each pet calculates its own cost (Dog, Cat and Bird do it differently).
    // Note: returns 0 if all pets are adopted or there are no pets.
    public double calculateTotalCareCost() {
        double total = 0;
        for (Pet p : getAvailablePets()) {
            total += p.calculateCareCost();
        }
        return total;
    }

    // ---------- lists ----------

    // Returns the pets that are not adopted.
    // Note: returns a new list, so changing it does not change the system.
    public ArrayList<Pet> getAvailablePets() {
        return filter(pets, p -> !p.isAdopted());
    }

    // Returns all supplies as a new list.
    // Note: changing the list does not change the system, but changing a
    // supply object inside it does.
    public ArrayList<Supply> getAllSupplies() {
        return new ArrayList<>(supplies.values());
    }

    // Returns the pets of one species ("Dog", "Cat" or "Bird"). Case is ignored.
    // Note: an unknown species or null returns an empty list. Adopted pets are included.
    public ArrayList<Pet> getPetsBySpecies(String species) {
        return filter(pets, p -> p.getSpecies().equalsIgnoreCase(species));
    }

    // Returns the supplies whose stock is less than or equal to the threshold.
    // Note: threshold 0 returns only the out-of-stock supplies. A negative threshold
    // returns an empty list.
    public ArrayList<Supply> getLowStockSupplies(int threshold) {
        return filter(getAllSupplies(), s -> s.isLowStock(threshold));
    }

    // Returns all pets sorted with the given comparator (for example PetAgeComparator).
    // Note: if c is null, the pets are sorted by name (Pet.compareTo).
    // Pets that are equal for the comparator keep their original order.
    // The original list is not changed.
    public ArrayList<Pet> getSortedPets(Comparator<Pet> c) {
        ArrayList<Pet> sorted = new ArrayList<>(pets);
        sorted.sort(c);
        return sorted;
    }

    // Generic method: returns the items of the list that match the condition.
    // The condition is usually given as a lambda, e.g. p -> !p.isAdopted().
    // Note: an empty list returns an empty list. The original list is not changed.
    public <T> ArrayList<T> filter(List<T> list, Predicate<T> condition) {
        ArrayList<T> result = new ArrayList<>();
        for (T item : list) {
            if (condition.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // Creates a report that contains all sales (uses the generic Report class).
    // Note: with no sales, the report has 0 items.
    public Report<Sale> generateSalesReport() {
        Report<Sale> report = new Report<>("Sales Report");
        for (Sale s : sales) {
            report.addItem(s);
        }
        return report;
    }

    // ---------- display ----------

    // Returns all pets as text, one per line, sorted by name (uses compareTo).
    // Note: returns an empty string if there are no pets. Adopted pets are included.
    public String displayPets() {
        ArrayList<Pet> sorted = new ArrayList<>(pets);
        Collections.sort(sorted); // uses compareTo
        String result = "";
        for (Pet p : sorted) {
            result += p + "\n";
        }
        return result;
    }

    // Returns all supplies as text, one per line.
    // Note: returns an empty string if there are no supplies.
    // The order comes from the HashMap and is not guaranteed.
    public String displaySupplies() {
        String result = "";
        for (Supply s : supplies.values()) {
            result += s + "\n";
        }
        return result;
    }

    // Returns all customers as text, one per line.
    // Note: returns an empty string if there are no customers.
    // The order comes from the HashSet and is random.
    public String displayCustomers() {
        String result = "";
        for (Customer c : customers) {
            result += c + "\n";
        }
        return result;
    }

    // Returns all sales as text, in the order they were made.
    // Note: returns an empty string if there are no sales.
    public String displaySales() {
        String result = "";
        for (Sale s : sales) {
            result += s + "\n";
        }
        return result;
    }

    // Returns all adoptions as text, in the order they were made.
    // Note: returns an empty string if there are no adoptions.
    public String displayAdoptions() {
        String result = "";
        for (Adoption a : adoptions) {
            result += a + "\n";
        }
        return result;
    }
}
