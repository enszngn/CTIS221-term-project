package petshop.system;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

import petshop.annotation.FiresEvent;
import petshop.event.EventType;
import petshop.event.PetShopEvent;
import petshop.exception.InvalidInputException;
import petshop.exception.PetAlreadyAdoptedException;
import petshop.exception.PetNotFoundException;
import petshop.interfaces.Discountable;
import petshop.interfaces.PetShopListener;
import petshop.model.Adoption;
import petshop.model.Bird;
import petshop.model.Cat;
import petshop.model.Customer;
import petshop.model.Dog;
import petshop.model.Food;
import petshop.model.Litter;
import petshop.model.Pet;
import petshop.model.Sale;
import petshop.model.Supply;
import petshop.model.Toy;
import petshop.model.Vaccination;
import petshop.util.Report;

/**
 * System class of the pet shop. It holds all data (pets, customers, supplies,
 * sales, adoptions) and the business logic. The GUI uses only this class.
 * When data is added, removed or updated, the registered
 * {@link PetShopListener} objects are notified.
 */
public class PetShopSystem {

    private static final int MAX_CAPACITY = 100;

    private ArrayList<Pet> pets = new ArrayList<Pet>();
    private HashSet<Customer> customers = new HashSet<Customer>();
    private HashMap<Integer, Supply> supplies = new HashMap<Integer, Supply>(); // key = supply ID
    private ArrayList<Sale> sales = new ArrayList<Sale>();
    private ArrayList<Adoption> adoptions = new ArrayList<Adoption>();

    // Deleted items that are still used in an old sale or adoption.
    // They are not shown, but they are saved so the old records can be read again.
    private ArrayList<Pet> removedPets = new ArrayList<Pet>();
    private ArrayList<Customer> removedCustomers = new ArrayList<Customer>();
    private ArrayList<Supply> removedSupplies = new ArrayList<Supply>();

    private ArrayList<PetShopListener> listeners = new ArrayList<PetShopListener>();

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
    @FiresEvent(EventType.PET_ADDED)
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
    @FiresEvent(EventType.SUPPLY_ADDED)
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
    @FiresEvent(EventType.CUSTOMER_ADDED)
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
    @FiresEvent(EventType.PET_REMOVED)
    public boolean removePet(int id) {
        Pet removed = null;
        boolean found = false;
        for (int i = 0; i < pets.size() && !found; i++) {
            if (pets.get(i).getPetId() == id) {
                removed = pets.remove(i);
                found = true;
            }
        }
        if (found) {
            if (removed.isAdopted()) {
                removedPets.add(removed);
            }
            fireEvent(new PetShopEvent(EventType.PET_REMOVED, removed, "Pet removed: " + removed.getName()));
        }
        return found;
    }

    // Removes the supply with the given ID. Fires SUPPLY_REMOVED.
    // Returns false if there is no supply with this ID.
    // Note: old sales of this supply stay in the sales list and still count in the revenue.
    @FiresEvent(EventType.SUPPLY_REMOVED)
    public boolean removeSupply(int id) {
        Supply removed = supplies.remove(id);
        if (removed == null) {
            return false;
        }
        boolean used = false;
        for (Sale sale : sales) {
            if (sale.getSupply() == removed) {
                used = true;
            }
        }
        if (used) {
            removedSupplies.add(removed);
        }
        fireEvent(new PetShopEvent(EventType.SUPPLY_REMOVED, removed, "Supply removed: " + removed.getName()));
        return true;
    }

    // Removes the customer with the given ID. Fires CUSTOMER_REMOVED.
    // Returns false if there is no customer with this ID.
    // Note: old sales and adoptions of this customer stay in the lists.
    @FiresEvent(EventType.CUSTOMER_REMOVED)
    public boolean removeCustomer(int id) {
        Customer c = searchCustomer(id);
        if (c == null) {
            return false;
        }
        customers.remove(c);
        boolean used = false;
        for (Sale sale : sales) {
            if (sale.getCustomer() == c) {
                used = true;
            }
        }
        for (Adoption a : adoptions) {
            if (a.getCustomer() == c) {
                used = true;
            }
        }
        if (used) {
            removedCustomers.add(c);
        }
        fireEvent(new PetShopEvent(EventType.CUSTOMER_REMOVED, c, "Customer removed: " + c.getFullName()));
        return true;
    }

    // Adds stock to a supply. Fires STOCK_UPDATED.
    // Error: throws InvalidInputException if the supply does not exist
    // or the amount is 0 or negative.
    @FiresEvent(EventType.STOCK_UPDATED)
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

    // Adds a vaccination to the pet with the given ID. Fires PET_UPDATED.
    // Error: throws PetNotFoundException if there is no pet with this ID.
    @FiresEvent(EventType.PET_UPDATED)
    public void addVaccination(int petId, Vaccination v) throws PetNotFoundException {
        Pet p = searchPet(petId);
        p.addVaccination(v);
        fireEvent(new PetShopEvent(EventType.PET_UPDATED, p, "Vaccine added: " + p.getName()));
    }

    // ---------- search ----------

    // Finds a pet by ID.
    // Error: throws PetNotFoundException if there is no pet with this ID.
    // Note: adopted pets are also found.
    public Pet searchPet(int id) throws PetNotFoundException {
        Pet foundPet = null;
        boolean found = false;
        for (int i = 0; i < pets.size() && !found; i++) {
            if (pets.get(i).getPetId() == id) {
                foundPet = pets.get(i);
                found = true;
            }
        }
        if (!found) {
            throw new PetNotFoundException("Pet not found: " + id);
        }
        return foundPet;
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
        Customer foundCustomer = null;
        for (Customer c : customers) {
            if (c.getCustomerId() == id) {
                foundCustomer = c;
            }
        }
        return foundCustomer;
    }

    // Finds pets whose name contains the given text. Case is ignored.
    // Note: an empty text matches all pets. "ar" matches "Karabas".
    // Returns an empty list if nothing matches.
    public ArrayList<Pet> searchPetsByName(String name) {
        ArrayList<Pet> result = new ArrayList<Pet>();
        for (Pet p : pets) {
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    // ---------- sale and adoption ----------

    /**
     * Sells a supply to a customer: decreases the stock, saves the sale, gives
     * loyalty points (1 point for each 10 TL) and fires SALE_COMPLETED.
     * If an exception is thrown, nothing changes.
     *
     * @param customerId ID of the customer who buys the supply
     * @param supplyId   ID of the supply to sell
     * @param quantity   how many to sell; must be positive and at most the stock
     * @return the saved sale
     * @throws InvalidInputException if the customer or supply does not exist,
     *         the quantity is 0 or negative, or the food is expired
     * @throws petshop.exception.InsufficientStockException if the quantity is
     *         more than the stock (unchecked)
     */
    @FiresEvent(EventType.SALE_COMPLETED)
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
    @FiresEvent(EventType.PET_ADOPTED)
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
    // and the ones that get a discount are counted. Prices are NOT changed here; the
    // discount is applied when the item is sold or adopted.
    // Note: adopted pets are not counted. Calling it many times gives the same
    // result and does not lower prices again.
    public int applyDiscounts() {
        ArrayList<Discountable> items = new ArrayList<Discountable>();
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
        return new ArrayList<Supply>(supplies.values());
    }

    // Returns the pets of one species ("Dog", "Cat" or "Bird"). Case is ignored.
    // Note: an unknown species or null returns an empty list. Adopted pets are included.
    public ArrayList<Pet> getPetsBySpecies(String species) {
        ArrayList<Pet> result = new ArrayList<Pet>();
        for (Pet p : pets) {
            if (p.getSpecies().equalsIgnoreCase(species)) {
                result.add(p);
            }
        }
        return result;
    }

    // Returns the supplies whose stock is less than or equal to the threshold.
    // Note: threshold 0 returns only the out-of-stock supplies. A negative threshold
    // returns an empty list.
    public ArrayList<Supply> getLowStockSupplies(int threshold) {
        ArrayList<Supply> result = new ArrayList<Supply>();
        for (Supply s : supplies.values()) {
            if (s.isLowStock(threshold)) {
                result.add(s);
            }
        }
        return result;
    }

    // Returns all pets sorted with the given comparator (for example PetAgeComparator).
    // Note: if c is null, the pets are sorted by name (Pet.compareTo).
    // Pets that are equal for the comparator keep their original order.
    // The original list is not changed.
    public ArrayList<Pet> getSortedPets(Comparator<Pet> c) {
        ArrayList<Pet> sorted = new ArrayList<Pet>(pets);
        sorted.sort(c);
        return sorted;
    }

    // Returns all supplies sorted with the given comparator (for example SupplyPriceComparator).
    // Note: the original data is not changed.
    public ArrayList<Supply> getSortedSupplies(Comparator<Supply> c) {
        ArrayList<Supply> sorted = getAllSupplies();
        sorted.sort(c);
        return sorted;
    }

    // Returns the pets that are not adopted as "ID-Name" (for the combo box).
    public String[] getAvailablePetNames() {
        ArrayList<Pet> available = getAvailablePets();
        String[] output = new String[available.size()];
        for (int i = 0; i < output.length; i++) {
            output[i] = available.get(i).getPetId() + "-" + available.get(i).getName();
        }
        return output;
    }

    // Returns all supplies as "ID-Name" (for the combo box).
    public String[] getSupplyNames() {
        ArrayList<Supply> all = getAllSupplies();
        String[] output = new String[all.size()];
        for (int i = 0; i < output.length; i++) {
            output[i] = all.get(i).getSupplyId() + "-" + all.get(i).getName();
        }
        return output;
    }

    /**
     * Generic method: returns the items of the list that match the condition.
     * The condition is usually given as a lambda, e.g. {@code p -> !p.isAdopted()}.
     * The original list is not changed.
     *
     * @param <T>       type of the items in the list
     * @param list      the list to search in
     * @param condition the condition an item must match
     * @return a new list with the matching items; empty if nothing matches
     */
    public <T> ArrayList<T> filter(List<T> list, Predicate<T> condition) {
        ArrayList<T> result = new ArrayList<T>();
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
        Report<Sale> report = new Report<Sale>("Sales Report");
        for (Sale s : sales) {
            report.addItem(s);
        }
        return report;
    }

    // ---------- display ----------

    // Returns all pets as text, one per line, sorted by name (uses compareTo).
    // Note: returns an empty string if there are no pets. Adopted pets are included.
    public String displayPets() {
        ArrayList<Pet> sorted = new ArrayList<Pet>(pets);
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

    // ---------- text file (save and load) ----------

    // Saves all data to the text file. Every line is one record and the values are
    // separated with ";". The old content of the file is replaced.
    // Error: throws InvalidInputException if the file cannot be written.
    public void saveTxt(String fileName) throws InvalidInputException {
        PrintWriter writer;
        try {
            writer = new PrintWriter(new File(fileName));
        } catch (FileNotFoundException exc) {
            throw new InvalidInputException("File cannot be written: " + fileName);
        }

        for (Customer c : customers) {
            writer.println(customerToTxt(c, "active"));
        }
        for (Customer c : removedCustomers) {
            writer.println(customerToTxt(c, "removed"));
        }
        for (Pet p : pets) {
            writer.println(petToTxt(p, "active"));
        }
        for (Pet p : removedPets) {
            writer.println(petToTxt(p, "removed"));
        }
        for (Supply s : supplies.values()) {
            writer.println(supplyToTxt(s, "active"));
        }
        for (Supply s : removedSupplies) {
            writer.println(supplyToTxt(s, "removed"));
        }
        for (Sale s : sales) {
            writer.println("SALE;" + s.getSaleId() + ";" + s.getCustomer().getCustomerId() + ";"
                    + s.getSupply().getSupplyId() + ";" + s.getQuantity() + ";" + s.getSaleDate() + ";" + s.getUnitPrice());
        }
        for (Adoption a : adoptions) {
            writer.println("ADOPTION;" + a.getAdoptionId() + ";" + a.getPet().getPetId() + ";"
                    + a.getCustomer().getCustomerId() + ";" + a.getAdoptionDate() + ";" + a.getAdoptionFee());
        }
        writer.close();
    }

    // Reads all data from the text file. The current data is replaced. Fires DATA_LOADED.
    // Error: throws InvalidInputException if the file does not exist or a line is wrong.
    // In that case the current data does not change.
    @FiresEvent(EventType.DATA_LOADED)
    public void readTxt(String fileName) throws InvalidInputException {
        File file = new File(fileName);
        Scanner scanner;
        String line;
        ArrayList<String> lines = new ArrayList<String>();

        try {
            scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                if (!line.isEmpty()) {
                    lines.add(line);
                }
            }
            scanner.close();
        } catch (FileNotFoundException exc) {
            throw new InvalidInputException("File not found: " + fileName);
        }

        PetShopSystem loaded = new PetShopSystem(); // first read into an empty system
        try {
            for (String record : lines) {
                loaded.addRecord(record.split(";", -1));
            }
        } catch (RuntimeException exc) { // wrong number, wrong date or missing value
            updateCounters();
            throw new InvalidInputException("The file is not valid: " + fileName);
        }

        pets = loaded.pets;
        customers = loaded.customers;
        supplies = loaded.supplies;
        sales = loaded.sales;
        adoptions = loaded.adoptions;
        removedPets = loaded.removedPets;
        removedCustomers = loaded.removedCustomers;
        removedSupplies = loaded.removedSupplies;
        updateCounters();
        fireEvent(new PetShopEvent(EventType.DATA_LOADED, this, "File is read: " + fileName));
    }

    // Returns the customer as one line of the text file.
    private String customerToTxt(Customer c, String status) {
        return "CUSTOMER;" + status + ";" + c.getCustomerId() + ";" + clean(c.getFirstName()) + ";" + clean(c.getLastName())
                + ";" + clean(c.getPhoneNumber()) + ";" + clean(c.getEmail()) + ";" + c.getLoyaltyPoints();
    }

    // Returns the pet as one line of the text file, and one more line for each vaccination.
    private String petToTxt(Pet p, String status) {
        String output = "PET;" + status + ";" + p.getPetId() + ";" + p.getSpecies() + ";" + clean(p.getName()) + ";" + p.getAge()
                + ";" + p.getGender() + ";" + clean(p.getBreed()) + ";" + p.getAdoptionFee() + ";" + p.isAdopted();
        if (p instanceof Dog) {
            output += ";" + ((Dog) p).isTrained() + ";" + ((Dog) p).getDailyWalkMinutes();
        } else if (p instanceof Cat) {
            output += ";" + ((Cat) p).getHairLength() + ";" + ((Cat) p).isNeutered();
        } else {
            output += ";" + ((Bird) p).isCanFly() + ";" + ((Bird) p).isCanTalk();
        }
        for (Vaccination v : p.getVaccinations()) {
            output += "\nVACCINATION;" + p.getPetId() + ";" + clean(v.getVaccineName()) + ";" + v.getDateGiven()
                    + ";" + v.getNextDueDate();
        }
        return output;
    }

    // Returns the supply as one line of the text file.
    private String supplyToTxt(Supply s, String status) {
        String output = "SUPPLY;" + status + ";" + s.getSupplyId() + ";" + s.getCategory() + ";" + clean(s.getName())
                + ";" + s.getPrice() + ";" + s.getStock();
        if (s instanceof Food) {
            output += ";" + ((Food) s).getWeight() + ";" + ((Food) s).getExpirationDate()
                    + ";" + clean(((Food) s).getTargetAnimalType());
        } else if (s instanceof Litter) {
            output += ";" + ((Litter) s).getWeight() + ";" + clean(((Litter) s).getMaterialType());
        } else {
            output += ";" + clean(((Toy) s).getMaterial()) + ";" + clean(((Toy) s).getRecommendedAnimalType());
        }
        return output;
    }

    // ";" separates the values in the file, so a ";" inside a text is saved as ",".
    private String clean(String text) {
        return text.replace(";", ",");
    }

    // Creates the object of one line of the text file and adds it to its list.
    // data[0] is the type of the record.
    private void addRecord(String[] data) {
        if (data[0].equals("CUSTOMER")) {
            Customer.setTotalCustomers(Integer.parseInt(data[2]) - 1); // the object gets its old ID
            Customer c = new Customer(data[3], data[4], data[5], data[6]);
            c.addLoyaltyPoints(Integer.parseInt(data[7]));
            if (data[1].equals("active")) {
                customers.add(c);
            } else {
                removedCustomers.add(c);
            }
        } else if (data[0].equals("PET")) {
            Pet p = createPet(data);
            if (data[1].equals("active")) {
                pets.add(p);
            } else {
                removedPets.add(p);
            }
        } else if (data[0].equals("VACCINATION")) {
            LocalDate.parse(data[3]); // check date format
            LocalDate.parse(data[4]);
            findPet(Integer.parseInt(data[1])).addVaccination(new Vaccination(data[2], data[3], data[4]));
        } else if (data[0].equals("SUPPLY")) {
            Supply s = createSupply(data);
            if (data[1].equals("active")) {
                supplies.put(s.getSupplyId(), s);
            } else {
                removedSupplies.add(s);
            }
        } else if (data[0].equals("SALE")) {
            Sale.setCount(Integer.parseInt(data[1]) - 1);
            Sale s = new Sale(findCustomer(Integer.parseInt(data[2])), findSupply(Integer.parseInt(data[3])),
                    Integer.parseInt(data[4]), data[5]);
            s.setUnitPrice(Double.parseDouble(data[6]));
            sales.add(s);
        } else if (data[0].equals("ADOPTION")) {
            Adoption.setCount(Integer.parseInt(data[1]) - 1);
            Adoption a = new Adoption(findPet(Integer.parseInt(data[2])), findCustomer(Integer.parseInt(data[3])), data[4]);
            a.setAdoptionFee(Double.parseDouble(data[5]));
            adoptions.add(a);
        } else {
            throw new IllegalArgumentException("Unknown record: " + data[0]);
        }
    }

    // Creates a Dog, Cat or Bird from one line of the text file.
    private Pet createPet(String[] data) {
        Pet p;
        String name = data[4];
        int age = Integer.parseInt(data[5]);
        String gender = data[6];
        String breed = data[7];
        double fee = Double.parseDouble(data[8]);

        Pet.setTotalPets(Integer.parseInt(data[2]) - 1); // the object gets its old ID
        if (data[3].equals("Dog")) {
            p = new Dog(name, age, gender, breed, fee, Boolean.parseBoolean(data[10]), Integer.parseInt(data[11]));
        } else if (data[3].equals("Cat")) {
            p = new Cat(name, age, gender, breed, fee, Double.parseDouble(data[10]), Boolean.parseBoolean(data[11]));
        } else {
            p = new Bird(name, age, gender, breed, fee, Boolean.parseBoolean(data[10]), Boolean.parseBoolean(data[11]));
        }
        p.setAdopted(Boolean.parseBoolean(data[9]));
        return p;
    }

    // Creates a Food, Litter or Toy from one line of the text file.
    private Supply createSupply(String[] data) {
        Supply s;
        String name = data[4];
        double price = Double.parseDouble(data[5]);
        int stock = Integer.parseInt(data[6]);

        Supply.setTotalSupplyTypes(Integer.parseInt(data[2]) - 1); // the object gets its old ID
        if (data[3].equals("Food")) {
            LocalDate.parse(data[8]); // check date format
            s = new Food(name, price, stock, Double.parseDouble(data[7]), data[8], data[9]);
        } else if (data[3].equals("Litter")) {
            s = new Litter(name, price, stock, Double.parseDouble(data[7]), data[8]);
        } else {
            s = new Toy(name, price, stock, data[7], data[8]);
        }
        return s;
    }

    // The three methods below also search the removed items, because an old sale or
    // adoption can belong to them. They are used only while reading the text file.
    private Pet findPet(int id) {
        ArrayList<Pet> all = new ArrayList<Pet>(pets);
        all.addAll(removedPets);
        Pet foundPet = null;
        for (int i = 0; i < all.size() && foundPet == null; i++) {
            if (all.get(i).getPetId() == id) {
                foundPet = all.get(i);
            }
        }
        if (foundPet == null) {
            throw new IllegalArgumentException("Pet not found: " + id);
        }
        return foundPet;
    }

    private Customer findCustomer(int id) {
        ArrayList<Customer> all = new ArrayList<Customer>(customers);
        all.addAll(removedCustomers);
        Customer foundCustomer = null;
        for (int i = 0; i < all.size() && foundCustomer == null; i++) {
            if (all.get(i).getCustomerId() == id) {
                foundCustomer = all.get(i);
            }
        }
        if (foundCustomer == null) {
            throw new IllegalArgumentException("Customer not found: " + id);
        }
        return foundCustomer;
    }

    private Supply findSupply(int id) {
        ArrayList<Supply> all = new ArrayList<Supply>(supplies.values());
        all.addAll(removedSupplies);
        Supply foundSupply = null;
        for (int i = 0; i < all.size() && foundSupply == null; i++) {
            if (all.get(i).getSupplyId() == id) {
                foundSupply = all.get(i);
            }
        }
        if (foundSupply == null) {
            throw new IllegalArgumentException("Supply not found: " + id);
        }
        return foundSupply;
    }

    // Sets the ID counters to the biggest used ID, so new objects get new IDs.
    private void updateCounters() {
        int max = 0;
        for (Pet p : pets) {
            max = Math.max(max, p.getPetId());
        }
        for (Pet p : removedPets) {
            max = Math.max(max, p.getPetId());
        }
        Pet.setTotalPets(max);

        max = 0;
        for (Customer c : customers) {
            max = Math.max(max, c.getCustomerId());
        }
        for (Customer c : removedCustomers) {
            max = Math.max(max, c.getCustomerId());
        }
        Customer.setTotalCustomers(max);

        max = 0;
        for (Supply s : supplies.values()) {
            max = Math.max(max, s.getSupplyId());
        }
        for (Supply s : removedSupplies) {
            max = Math.max(max, s.getSupplyId());
        }
        Supply.setTotalSupplyTypes(max);

        max = 0;
        for (Sale s : sales) {
            max = Math.max(max, s.getSaleId());
        }
        Sale.setCount(max);

        max = 0;
        for (Adoption a : adoptions) {
            max = Math.max(max, a.getAdoptionId());
        }
        Adoption.setCount(max);
    }
}
