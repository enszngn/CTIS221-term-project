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

public class PetShopSystem {

    private static final int MAX_CAPACITY = 100;

    private ArrayList<Pet> pets = new ArrayList<Pet>();
    private HashSet<Customer> customers = new HashSet<Customer>();
    private HashMap<Integer, Supply> supplies = new HashMap<Integer, Supply>();
    private ArrayList<Sale> sales = new ArrayList<Sale>();
    private ArrayList<Adoption> adoptions = new ArrayList<Adoption>();

    private ArrayList<Pet> removedPets = new ArrayList<Pet>();
    private ArrayList<Customer> removedCustomers = new ArrayList<Customer>();
    private ArrayList<Supply> removedSupplies = new ArrayList<Supply>();

    private ArrayList<PetShopListener> listeners = new ArrayList<PetShopListener>();

    public PetShopSystem() {
    }

    public void addListener(PetShopListener l) {
        listeners.add(l);
    }

    public void removeListener(PetShopListener l) {
        listeners.remove(l);
    }

    private void fireEvent(PetShopEvent e) {
        for (PetShopListener l : listeners) {
            l.onPetShopEvent(e);
        }
    }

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

    @FiresEvent(EventType.PET_UPDATED)
    public void addVaccination(int petId, Vaccination v) throws PetNotFoundException {
        Pet p = searchPet(petId);
        p.addVaccination(v);
        fireEvent(new PetShopEvent(EventType.PET_UPDATED, p, "Vaccine added: " + p.getName()));
    }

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

    public Supply searchSupply(int id) {
        return supplies.get(id);
    }

    public Customer searchCustomer(int id) {
        Customer foundCustomer = null;
        for (Customer c : customers) {
            if (c.getCustomerId() == id) {
                foundCustomer = c;
            }
        }
        return foundCustomer;
    }

    public ArrayList<Pet> searchPetsByName(String name) {
        ArrayList<Pet> result = new ArrayList<Pet>();
        for (Pet p : pets) {
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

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
        c.addLoyaltyPoints((int) (sale.calculateTotal() / 10));
        fireEvent(new PetShopEvent(EventType.SALE_COMPLETED, sale, sale.toString()));
        return sale;
    }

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

    public double calculateInventoryValue() {
        double total = 0;
        for (Supply s : supplies.values()) {
            total += s.getInventoryValue();
        }
        return total;
    }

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

    public double calculateTotalCareCost() {
        double total = 0;
        for (Pet p : getAvailablePets()) {
            total += p.calculateCareCost();
        }
        return total;
    }

    public ArrayList<Pet> getAvailablePets() {
        return filter(pets, p -> !p.isAdopted());
    }

    public ArrayList<Supply> getAllSupplies() {
        return new ArrayList<Supply>(supplies.values());
    }

    public ArrayList<Pet> getPetsBySpecies(String species) {
        ArrayList<Pet> result = new ArrayList<Pet>();
        for (Pet p : pets) {
            if (p.getSpecies().equalsIgnoreCase(species)) {
                result.add(p);
            }
        }
        return result;
    }

    public ArrayList<Supply> getLowStockSupplies(int threshold) {
        ArrayList<Supply> result = new ArrayList<Supply>();
        for (Supply s : supplies.values()) {
            if (s.isLowStock(threshold)) {
                result.add(s);
            }
        }
        return result;
    }

    public ArrayList<Pet> getSortedPets(Comparator<Pet> c) {
        ArrayList<Pet> sorted = new ArrayList<Pet>(pets);
        sorted.sort(c);
        return sorted;
    }

    public ArrayList<Supply> getSortedSupplies(Comparator<Supply> c) {
        ArrayList<Supply> sorted = getAllSupplies();
        sorted.sort(c);
        return sorted;
    }

    public String[] getAvailablePetNames() {
        ArrayList<Pet> available = getAvailablePets();
        String[] output = new String[available.size()];
        for (int i = 0; i < output.length; i++) {
            output[i] = available.get(i).getPetId() + "-" + available.get(i).getName();
        }
        return output;
    }

    public String[] getSupplyNames() {
        ArrayList<Supply> all = getAllSupplies();
        String[] output = new String[all.size()];
        for (int i = 0; i < output.length; i++) {
            output[i] = all.get(i).getSupplyId() + "-" + all.get(i).getName();
        }
        return output;
    }

    public <T> ArrayList<T> filter(List<T> list, Predicate<T> condition) {
        ArrayList<T> result = new ArrayList<T>();
        for (T item : list) {
            if (condition.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public Report<Sale> generateSalesReport() {
        Report<Sale> report = new Report<Sale>("Sales Report");
        for (Sale s : sales) {
            report.addItem(s);
        }
        return report;
    }

    public String displayPets() {
        ArrayList<Pet> sorted = new ArrayList<Pet>(pets);
        Collections.sort(sorted);
        String result = "";
        for (Pet p : sorted) {
            result += p + "\n";
        }
        return result;
    }

    public String displaySupplies() {
        String result = "";
        for (Supply s : supplies.values()) {
            result += s + "\n";
        }
        return result;
    }

    public String displayCustomers() {
        String result = "";
        for (Customer c : customers) {
            result += c + "\n";
        }
        return result;
    }

    public String displaySales() {
        String result = "";
        for (Sale s : sales) {
            result += s + "\n";
        }
        return result;
    }

    public String displayAdoptions() {
        String result = "";
        for (Adoption a : adoptions) {
            result += a + "\n";
        }
        return result;
    }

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

        PetShopSystem loaded = new PetShopSystem();
        try {
            for (String record : lines) {
                loaded.addRecord(record.split(";", -1));
            }
        } catch (RuntimeException exc) {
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

    private String customerToTxt(Customer c, String status) {
        return "CUSTOMER;" + status + ";" + c.getCustomerId() + ";" + clean(c.getFirstName()) + ";" + clean(c.getLastName())
                + ";" + clean(c.getPhoneNumber()) + ";" + clean(c.getEmail()) + ";" + c.getLoyaltyPoints();
    }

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

    private String clean(String text) {
        return text.replace(";", ",");
    }

    private void addRecord(String[] data) {
        if (data[0].equals("CUSTOMER")) {
            Customer.setTotalCustomers(Integer.parseInt(data[2]) - 1);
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
            LocalDate.parse(data[3]);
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

    private Pet createPet(String[] data) {
        Pet p;
        String name = data[4];
        int age = Integer.parseInt(data[5]);
        String gender = data[6];
        String breed = data[7];
        double fee = Double.parseDouble(data[8]);

        Pet.setTotalPets(Integer.parseInt(data[2]) - 1);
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

    private Supply createSupply(String[] data) {
        Supply s;
        String name = data[4];
        double price = Double.parseDouble(data[5]);
        int stock = Integer.parseInt(data[6]);

        Supply.setTotalSupplyTypes(Integer.parseInt(data[2]) - 1);
        if (data[3].equals("Food")) {
            LocalDate.parse(data[8]);
            s = new Food(name, price, stock, Double.parseDouble(data[7]), data[8], data[9]);
        } else if (data[3].equals("Litter")) {
            s = new Litter(name, price, stock, Double.parseDouble(data[7]), data[8]);
        } else {
            s = new Toy(name, price, stock, data[7], data[8]);
        }
        return s;
    }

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
