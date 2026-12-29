package petshop.system;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.function.Predicate;

import petshop.annotation.BusinessRule;
import petshop.event.EventType;
import petshop.event.PetShopEvent;
import petshop.exception.InsufficientStockException;
import petshop.interfaces.Discountable;
import petshop.interfaces.PetShopListener;
import petshop.model.*;
import petshop.util.Report;

/**
 * Manages the pets, customers, supplies, sales and adoptions of the shop.
 * Pets, customers and supplies have manually entered unique positive IDs. This class
 * controls every addition, search, deletion, transaction and calculation
 * so that Swing frames do not manipulate collections directly.
 * Records referenced by transactions cannot be deleted, because sales and
 * adoptions store references to the original objects. Successful changes
 * notify registered listeners using custom events.
 * Data is loaded from and saved to a semicolon-separated text file; prices
 * paid in past transactions are restored without changing the current stock.
 */
public class PetShopSystem {
    private ArrayList<Pet> pets = new ArrayList<Pet>();
    private HashSet<Customer> customers = new HashSet<Customer>();
    private HashMap<Integer, Supply> supplies = new HashMap<Integer, Supply>();
    private ArrayList<Sale> sales = new ArrayList<Sale>();
    private ArrayList<Adoption> adoptions = new ArrayList<Adoption>();
    private ArrayList<PetShopListener> listeners = new ArrayList<PetShopListener>();

    public PetShopSystem() {
    }

    /** Registers a listener to receive shop change notifications. */
    public void addListener(PetShopListener l) {
        listeners.add(l);
    }

    private void fireEvent(PetShopEvent e) {
        for (PetShopListener l : listeners) {
            l.onPetShopEvent(e);
        }
    }

    private boolean isValidText(String text) {
        return !text.trim().isEmpty() && !text.contains(";")
                && !text.contains("\n") && !text.contains("\r");
    }

    private void validatePet(Pet p) {
        if (p.getPetId() <= 0) {
            throw new IllegalArgumentException("Pet ID must be positive.");
        }
        if (!isValidText(p.getName()) || !isValidText(p.getBreed())
                || !isValidText(p.getGender())) {
            throw new IllegalArgumentException("Enter valid pet details (no semicolons).");
        }
        if (p.getAge() < 0 || !Double.isFinite(p.getAdoptionFee()) || p.getAdoptionFee() < 0) {
            throw new IllegalArgumentException("Age and fee cannot be negative.");
        }
        if (p instanceof Dog && ((Dog) p).getDailyWalkMinutes() < 0) {
            throw new IllegalArgumentException("Daily walk minutes cannot be negative.");
        }
        if (p instanceof Cat && (!Double.isFinite(((Cat) p).getHairLength()) || ((Cat) p).getHairLength() < 0)) {
            throw new IllegalArgumentException("Hair length must be a non-negative number.");
        }
    }

    /** Validates a pet and adds it only if its ID is unique. */
    public boolean addPet(Pet p) {
        validatePet(p);
        if (pets.contains(p)) {
            return false;
        }
        pets.add(p);
        fireEvent(new PetShopEvent(EventType.PET_ADDED, p, "Pet added: " + p.getName()));
        return true;
    }

    private void validateSupply(Supply s) {
        if (s.getSupplyId() <= 0) {
            throw new IllegalArgumentException("Supply ID must be positive.");
        }
        if (!isValidText(s.getName()) || !Double.isFinite(s.getPrice())
                || s.getPrice() <= 0 || s.getStock() < 0) {
            throw new IllegalArgumentException("Enter a valid name, positive price and non-negative stock.");
        }
        if (s instanceof Food) {
            Food f = (Food) s;
            if (!Double.isFinite(f.getWeight()) || f.getWeight() <= 0 || !isValidText(f.getTargetAnimalType())) {
                throw new IllegalArgumentException("Enter a positive food weight and valid target animal.");
            }
            LocalDate.parse(f.getExpirationDate());
        } else if (s instanceof Litter) {
            Litter l = (Litter) s;
            if (!Double.isFinite(l.getWeight()) || l.getWeight() <= 0 || !isValidText(l.getMaterialType())) {
                throw new IllegalArgumentException("Enter a positive litter weight and valid material.");
            }
        } else if (s instanceof Toy) {
            Toy t = (Toy) s;
            if (!isValidText(t.getMaterial()) || !isValidText(t.getRecommendedAnimalType())) {
                throw new IllegalArgumentException("Enter a valid toy material and recommended animal.");
            }
        }
    }

    /** Adds a validated supply if its ID is not already in the map. */
    public boolean addSupply(Supply s) {
        validateSupply(s);
        if (supplies.containsKey(s.getSupplyId())) {
            return false;
        }
        supplies.put(s.getSupplyId(), s);
        fireEvent(new PetShopEvent(EventType.SUPPLY_ADDED, s, "Supply added: " + s.getName()));
        return true;
    }

    /** Registers a validated customer with a unique ID. */
    public boolean addCustomer(Customer c) {
        if (c.getCustomerId() <= 0) {
            throw new IllegalArgumentException("Customer ID must be positive.");
        }
        if (!isValidText(c.getFirstName()) || !isValidText(c.getLastName())
                || !c.getPhoneNumber().matches("[+0-9 ()-]+") || !c.getPhoneNumber().matches(".*[0-9].*")) {
            throw new IllegalArgumentException("Enter valid names and phone number.");
        }
        if (!customers.add(c)) {
            return false;
        }
        fireEvent(new PetShopEvent(EventType.CUSTOMER_ADDED, c, "Customer added: " + c.getFullName()));
        return true;
    }

    /** Searches for a pet by ID, returning null when not found. */
    public Pet searchPet(int id) {
        for (Pet p : pets) {
            if (p.getPetId() == id) {
                return p;
            }
        }
        return null;
    }

    /** Searches for a customer by ID, returning null when not found. */
    public Customer searchCustomer(int id) {
        for (Customer c : customers) {
            if (c.getCustomerId() == id) {
                return c;
            }
        }
        return null;
    }

    /** Searches for a supply by its unique map key. */
    public Supply searchSupply(int id) {
        return supplies.get(id);
    }

    /** Removes a pet only if no adoption exists. */
    public boolean removePet(int id) {
        Pet p = searchPet(id);
        if (p == null) {
            return false;
        }
        if (p.isAdopted()) {
            throw new IllegalArgumentException("An adopted pet cannot be deleted.");
        }
        pets.remove(p);
        fireEvent(new PetShopEvent(EventType.PET_REMOVED, p, "Pet removed: " + p.getName()));
        return true;
    }

    /** Removes a supply only if it has no sales history. */
    public boolean removeSupply(int id) {
        Supply s = searchSupply(id);
        if (s == null) {
            return false;
        }
        for (Sale sale : sales) {
            if (sale.getSupply() == s) {
                throw new IllegalArgumentException("A supply with sales records cannot be deleted.");
            }
        }
        supplies.remove(id);
        fireEvent(new PetShopEvent(EventType.SUPPLY_REMOVED, s, "Supply removed: " + s.getName()));
        return true;
    }

    /** Removes a customer only if no transaction references that customer. */
    public boolean removeCustomer(int id) {
        Customer c = searchCustomer(id);
        if (c == null) {
            return false;
        }
        for (Sale s : sales) {
            if (s.getCustomer().equals(c)) {
                throw new IllegalArgumentException("A customer with sales records cannot be deleted.");
            }
        }
        for (Adoption a : adoptions) {
            if (a.getCustomer().equals(c)) {
                throw new IllegalArgumentException("A customer with adoption records cannot be deleted.");
            }
        }
        customers.remove(c);
        fireEvent(new PetShopEvent(EventType.CUSTOMER_REMOVED, c, "Customer removed: " + c.getFullName()));
        return true;
    }

    /** Increases stock by a valid positive amount and notifies listeners. */
    public void restockSupply(int id, int amount) {
        Supply s = searchSupply(id);
        if (s == null) {
            throw new IllegalArgumentException("Supply not found.");
        }
        if (amount <= 0 || amount > Integer.MAX_VALUE - s.getStock()) {
            throw new IllegalArgumentException("Enter a valid positive quantity.");
        }
        s.increaseStock(amount);
        fireEvent(new PetShopEvent(EventType.STOCK_UPDATED, s, "Stock updated: " + s.getName()));
    }

    /**
     * Completes a sale for an existing customer and supply. The quantity
     * must be positive, food must not be expired, and enough units must be
     * available. The sale price is calculated using the stock before the
     * sale, so the correct discount is recorded. Stock is reduced only
     * after validation succeeds, and listeners are then notified.
     *
     * @param customerId the ID of the customer buying the supply
     * @param supplyId the ID of the supply to sell
     * @param quantity the number of units requested
     * @return the newly recorded sale with its actual unit price
     * @throws IllegalArgumentException if IDs, quantity or expiry are invalid
     * @throws InsufficientStockException if the quantity exceeds available stock
     */
    @BusinessRule("A sale cannot exceed available stock.")
    public Sale sellSupply(int customerId, int supplyId, int quantity) {
        Customer c = searchCustomer(customerId);
        Supply s = searchSupply(supplyId);
        if (c == null || s == null) {
            throw new IllegalArgumentException("Customer or supply not found.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        if (s instanceof Food && ((Food) s).isExpired()) {
            throw new IllegalArgumentException("Expired food cannot be sold.");
        }
        if (quantity > s.getStock()) {
            throw new InsufficientStockException("Not enough stock. Available: " + s.getStock());
        }
        Sale sale = new Sale(c, s, quantity, LocalDate.now().toString());
        s.decreaseStock(quantity);
        sales.add(sale);
        fireEvent(new PetShopEvent(EventType.SALE_COMPLETED, sale, sale.toString()));
        return sale;
    }

    /** Records the adoption, its fee and the pet's new status. */
    @BusinessRule("A pet can be adopted only once.")
    public Adoption adoptPet(int customerId, int petId) {
        Customer c = searchCustomer(customerId);
        Pet p = searchPet(petId);
        if (c == null || p == null) {
            throw new IllegalArgumentException("Customer or pet not found.");
        }
        if (p.isAdopted()) {
            throw new IllegalArgumentException(p.getName() + " is already adopted.");
        }
        p.setAdopted(true);
        Adoption a = new Adoption(p, c, LocalDate.now().toString());
        adoptions.add(a);
        fireEvent(new PetShopEvent(EventType.PET_ADOPTED, a, a.toString()));
        return a;
    }

    /** Returns the total amount received from sales and adoptions. */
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

    /** Returns the total monthly care cost of available pets. */
    public double calculateTotalCareCost() {
        double total = 0;
        for (Pet p : getAvailablePets()) {
            total += p.calculateCareCost();
        }
        return total;
    }

    /**
     * Selects items that satisfy the supplied condition without changing the original list.
     * @param <T> the type of record
     * @param list the original list
     * @param condition the filtering condition, such as a lambda expression
     * @return a new list containing matching records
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

    public ArrayList<Pet> getAvailablePets() {
        return filter(pets, p -> !p.isAdopted());
    }

    public ArrayList<Pet> searchPetsByName(String name) {
        return filter(pets, p -> p.getName().toLowerCase().contains(name.toLowerCase()));
    }

    public String[] getAvailablePetNames() {
        ArrayList<Pet> available = getAvailablePets();
        String[] names = new String[available.size()];
        for (int i = 0; i < names.length; i++) {
            Pet p = available.get(i);
            double fee = p.getAdoptionFee();
            if (p.discount()) {
                fee *= 1 - Discountable.DISCOUNT_RATE;
            }
            names[i] = String.format("%d-%s (%s) | %.2f TL", p.getPetId(), p.getName(), p.getSpecies(), fee);
        }
        return names;
    }

    public String[] getSupplyNames() {
        ArrayList<Supply> available = new ArrayList<Supply>();
        for (Supply s : supplies.values()) {
            if (s.getStock() > 0 && (!(s instanceof Food) || !((Food) s).isExpired())) {
                available.add(s);
            }
        }
        String[] names = new String[available.size()];
        for (int i = 0; i < names.length; i++) {
            Supply s = available.get(i);
            double price = Supply.calculateSalePrice(s);
            names[i] = String.format("%d-%s | %.2f TL | stock: %d", s.getSupplyId(), s.getName(), price, s.getStock());
        }
        return names;
    }

    public String[] getCustomerNames() {
        String[] names = new String[customers.size()];
        int i = 0;
        for (Customer c : customers) {
            names[i++] = c.getCustomerId() + "-" + c.getFullName();
        }
        return names;
    }

    private <T> String formatRecords(List<T> records) {
        String result = "";
        for (T item : records) {
            result += item + "\n----------------------------------------\n";
        }
        return result.isEmpty() ? "No records found." : result;
    }

    public String displayPets() {
        return formatRecords(pets);
    }

    /** Returns pets sorted by a comparator, or by name when it is null. */
    public String displaySortedPets(Comparator<Pet> comparator) {
        ArrayList<Pet> sorted = new ArrayList<Pet>(pets);
        sorted.sort(comparator);
        return formatRecords(sorted);
    }

    public String displayPetsByName(String name) {
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter a pet name.");
        }
        return formatRecords(searchPetsByName(name));
    }

    public String displayCustomers() {
        return formatRecords(new ArrayList<Customer>(customers));
    }

    public String displaySupplies() {
        return formatRecords(new ArrayList<Supply>(supplies.values()));
    }

    public String displaySales() {
        Report<Sale> report = new Report<Sale>("Sales Report");
        for (Sale s : sales) {
            report.addItem(s);
        }
        return report.generate();
    }

    public String displayAdoptions() {
        return formatRecords(adoptions);
    }

    public String displayMoneySummary() {
        return String.format("Total revenue: %.2f TL\nMonthly care cost (available pets): %.2f TL",
                calculateTotalRevenue(), calculateTotalCareCost());
    }

    /** Returns only pets of the selected species using the generic filter. */
    public String displayPetsBySpecies(String species) {
        return formatRecords(filter(pets, p -> p.getSpecies().equalsIgnoreCase(species)));
    }

    /** Saves all records and actual transaction prices to the text file. */
    public void saveTxt(String fileName) throws FileNotFoundException {
        PrintWriter writer = new PrintWriter(new File(fileName));
        for (Customer c : customers) {
            writer.println("CUSTOMER;" + c.getCustomerId() + ";" + c.getFirstName() + ";"
                    + c.getLastName() + ";" + c.getPhoneNumber());
        }
        for (Pet p : pets) {
            writer.println(petToTxt(p));
        }
        for (Supply s : supplies.values()) {
            writer.println(supplyToTxt(s));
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
        if (writer.checkError()) {
            throw new FileNotFoundException("File could not be saved: " + fileName);
        }
    }

    /** Loads records from the text file without replacing current data if parsing fails. */
    public void readTxt(String fileName) throws FileNotFoundException {
        PetShopSystem loaded = new PetShopSystem();
        Scanner scanner = new Scanner(new File(fileName));
        try {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (!line.trim().isEmpty()) {
                    loaded.addRecord(line.split(";", -1));
                }
            }
            if (scanner.ioException() != null) {
                throw new IllegalArgumentException("File could not be read.");
            }
        } catch (RuntimeException ex) {
            updateCounters();
            throw new IllegalArgumentException("Invalid file: " + fileName + " (" + ex.getMessage() + ")");
        } finally {
            scanner.close();
        }
        pets = loaded.pets;
        customers = loaded.customers;
        supplies = loaded.supplies;
        sales = loaded.sales;
        adoptions = loaded.adoptions;
        updateCounters();
        fireEvent(new PetShopEvent(EventType.DATA_LOADED, this, "File is read: " + fileName));
    }

    private String petToTxt(Pet p) {
        String text = "PET;" + p.getPetId() + ";" + p.getSpecies() + ";" + p.getName() + ";"
                + p.getAge() + ";" + p.getGender() + ";" + p.getBreed() + ";" + p.getAdoptionFee();
        if (p instanceof Dog) {
            Dog d = (Dog) p;
            return text + ";" + d.isTrained() + ";" + d.getDailyWalkMinutes();
        } else if (p instanceof Cat) {
            Cat c = (Cat) p;
            return text + ";" + c.getHairLength() + ";" + c.isNeutered();
        }
        Bird b = (Bird) p;
        return text + ";" + b.isCanFly() + ";" + b.isCanTalk();
    }

    private String supplyToTxt(Supply s) {
        String text = "SUPPLY;" + s.getSupplyId() + ";" + s.getCategory() + ";" + s.getName()
                + ";" + s.getPrice() + ";" + s.getStock();
        if (s instanceof Food) {
            Food f = (Food) s;
            return text + ";" + f.getWeight() + ";" + f.getExpirationDate() + ";" + f.getTargetAnimalType();
        } else if (s instanceof Litter) {
            Litter l = (Litter) s;
            return text + ";" + l.getWeight() + ";" + l.getMaterialType();
        }
        Toy t = (Toy) s;
        return text + ";" + t.getMaterial() + ";" + t.getRecommendedAnimalType();
    }

    private void addRecord(String[] data) {
        int id = Integer.parseInt(data[1]);
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive.");
        }
        if (data[0].equals("CUSTOMER")) {
            if (!addCustomer(new Customer(id, data[2], data[3], data[4]))) {
                throw new IllegalArgumentException("Duplicate customer ID.");
            }
        } else if (data[0].equals("PET")) {
            if (!addPet(createPet(data))) {
                throw new IllegalArgumentException("Duplicate pet ID.");
            }
        } else if (data[0].equals("SUPPLY")) {
            if (!addSupply(createSupply(data))) {
                throw new IllegalArgumentException("Duplicate supply ID.");
            }
        } else if (data[0].equals("SALE")) {
            Customer c = searchCustomer(Integer.parseInt(data[2]));
            Supply s = searchSupply(Integer.parseInt(data[3]));
            int quantity = Integer.parseInt(data[4]);
            double price = Double.parseDouble(data[6]);
            LocalDate.parse(data[5]);
            if (c == null || s == null || quantity <= 0 || !Double.isFinite(price) || price <= 0) {
                throw new IllegalArgumentException("Invalid sale record.");
            }
            Sale.setCount(id - 1);
            Sale sale = new Sale(c, s, quantity, data[5]);
            sale.setUnitPrice(price);
            for (Sale old : sales) {
                if (old.getSaleId() == id) {
                    throw new IllegalArgumentException("Duplicate sale ID.");
                }
            }
            sales.add(sale);
        } else if (data[0].equals("ADOPTION")) {
            Pet p = searchPet(Integer.parseInt(data[2]));
            Customer c = searchCustomer(Integer.parseInt(data[3]));
            double fee = Double.parseDouble(data[5]);
            LocalDate.parse(data[4]);
            if (p == null || c == null || p.isAdopted() || !Double.isFinite(fee) || fee < 0) {
                throw new IllegalArgumentException("Invalid adoption record.");
            }
            for (Adoption old : adoptions) {
                if (old.getAdoptionId() == id) {
                    throw new IllegalArgumentException("Duplicate adoption ID.");
                }
            }
            Adoption.setCount(id - 1);
            Adoption a = new Adoption(p, c, data[4]);
            a.setAdoptionFee(fee);
            p.setAdopted(true);
            adoptions.add(a);
        } else {
            throw new IllegalArgumentException("Unknown record type.");
        }
    }

    private Pet createPet(String[] data) {
        int id = Integer.parseInt(data[1]);
        String name = data[3];
        int age = Integer.parseInt(data[4]);
        String gender = data[5];
        String breed = data[6];
        double fee = Double.parseDouble(data[7]);
        if (data[2].equals("Dog")) {
            return new Dog(id, name, age, gender, breed, fee, Boolean.parseBoolean(data[8]), Integer.parseInt(data[9]));
        } else if (data[2].equals("Cat")) {
            return new Cat(id, name, age, gender, breed, fee, Double.parseDouble(data[8]), Boolean.parseBoolean(data[9]));
        } else if (data[2].equals("Bird")) {
            return new Bird(id, name, age, gender, breed, fee, Boolean.parseBoolean(data[8]), Boolean.parseBoolean(data[9]));
        }
        throw new IllegalArgumentException("Unknown pet species.");
    }

    private Supply createSupply(String[] data) {
        int id = Integer.parseInt(data[1]);
        String name = data[3];
        double price = Double.parseDouble(data[4]);
        int stock = Integer.parseInt(data[5]);
        if (data[2].equals("Food")) {
            return new Food(id, name, price, stock, Double.parseDouble(data[6]), data[7], data[8]);
        } else if (data[2].equals("Litter")) {
            return new Litter(id, name, price, stock, Double.parseDouble(data[6]), data[7]);
        } else if (data[2].equals("Toy")) {
            return new Toy(id, name, price, stock, data[6], data[7]);
        }
        throw new IllegalArgumentException("Unknown supply category.");
    }

    private void updateCounters() {
        int max = 0;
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
