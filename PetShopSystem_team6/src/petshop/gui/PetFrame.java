package petshop.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import petshop.comparator.PetAgeComparator;
import petshop.comparator.PetFeeComparator;
import petshop.exception.InvalidInputException;
import petshop.exception.PetNotFoundException;
import petshop.model.Bird;
import petshop.model.Cat;
import petshop.model.Dog;
import petshop.model.Pet;
import petshop.model.Vaccination;
import petshop.system.PetShopSystem;

// Frame for pets: add, delete, search, display, sort and add vaccination.
public class PetFrame extends JFrame {

    private PetShopSystem system;

    private JComboBox<String> cbSpecies = new JComboBox<>(new String[] {"Dog", "Cat", "Bird"});
    private JComboBox<String> cbGender = new JComboBox<>(new String[] {"Male", "Female"});
    private JComboBox<String> cbSort = new JComboBox<>(new String[] {"Name", "Age", "Fee"});
    private JTextField tfName = new JTextField();
    private JTextField tfAge = new JTextField();
    private JTextField tfBreed = new JTextField();
    private JTextField tfFee = new JTextField();
    private JLabel lbExtra1 = new JLabel();
    private JLabel lbExtra2 = new JLabel();
    private JTextField tfExtra1 = new JTextField();
    private JTextField tfExtra2 = new JTextField();
    private JTextField tfId = new JTextField();
    private JTextField tfVaccine = new JTextField();
    private JTextField tfDateGiven = new JTextField();
    private JTextField tfNextDue = new JTextField();
    private JTextArea taOutput = new JTextArea(12, 60);

    // Builds the window: the form fields, the buttons and the text area,
    // and connects every button to its method with a lambda.
    public PetFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Pets");

        JPanel pnlForm = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlForm.add(new JLabel("Species:"));
        pnlForm.add(cbSpecies);
        pnlForm.add(new JLabel("Name:"));
        pnlForm.add(tfName);
        pnlForm.add(new JLabel("Age:"));
        pnlForm.add(tfAge);
        pnlForm.add(new JLabel("Gender:"));
        pnlForm.add(cbGender);
        pnlForm.add(new JLabel("Breed:"));
        pnlForm.add(tfBreed);
        pnlForm.add(new JLabel("Adoption Fee:"));
        pnlForm.add(tfFee);
        pnlForm.add(lbExtra1);
        pnlForm.add(tfExtra1);
        pnlForm.add(lbExtra2);
        pnlForm.add(tfExtra2);
        pnlForm.add(new JLabel("Pet ID (delete / search / vaccine):"));
        pnlForm.add(tfId);
        pnlForm.add(new JLabel("Vaccine Name:"));
        pnlForm.add(tfVaccine);
        pnlForm.add(new JLabel("Date Given (yyyy-MM-dd):"));
        pnlForm.add(tfDateGiven);
        pnlForm.add(new JLabel("Next Due Date (yyyy-MM-dd):"));
        pnlForm.add(tfNextDue);
        pnlForm.add(new JLabel("Sort By:"));
        pnlForm.add(cbSort);

        JButton btnAdd = new JButton("Add");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnDisplay = new JButton("Display");
        JButton btnSort = new JButton("Sort");
        JButton btnVaccine = new JButton("Add Vaccine");
        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btnAdd);
        pnlButtons.add(btnDelete);
        pnlButtons.add(btnSearch);
        pnlButtons.add(btnDisplay);
        pnlButtons.add(btnSort);
        pnlButtons.add(btnVaccine);

        taOutput.setEditable(false);
        add(pnlForm, BorderLayout.NORTH);
        add(new JScrollPane(taOutput), BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);

        cbSpecies.addActionListener(e -> changeLabels());
        changeLabels();

        btnAdd.addActionListener(e -> addPet());
        btnDelete.addActionListener(e -> deletePet());
        btnSearch.addActionListener(e -> searchPet());
        btnDisplay.addActionListener(e -> taOutput.setText(system.displayPets()));
        btnSort.addActionListener(e -> sortPets());
        btnVaccine.addActionListener(e -> addVaccine());

        pack();
    }

    // Changes the labels of the last two fields when the species combo box changes
    // (Dog: trained / walk minutes, Cat: hair length / neutered, Bird: can fly / can talk).
    // Note: the old text in the fields is not cleared.
    private void changeLabels() {
        String species = cbSpecies.getSelectedItem().toString();
        if (species.equals("Dog")) {
            lbExtra1.setText("Trained (yes/no):");
            lbExtra2.setText("Daily Walk Minutes:");
        } else if (species.equals("Cat")) {
            lbExtra1.setText("Hair Length (cm):");
            lbExtra2.setText("Neutered (yes/no):");
        } else {
            lbExtra1.setText("Can Fly (yes/no):");
            lbExtra2.setText("Can Talk (yes/no):");
        }
    }

    // Reads the form, creates a Dog, Cat or Bird and adds it through the system.
    // Error: shows a message if age, fee, walk minutes or hair length is not a number,
    // if the system rejects the data (InvalidInputException), or if the shop is full.
    // Note: for yes/no fields, only "yes" (any case) means true; anything else,
    // even "y" or an empty field, means false. Decimals must use a dot (10.5), not a comma.
    private void addPet() {
        try {
            String name = tfName.getText();
            int age = Integer.parseInt(tfAge.getText());
            String gender = cbGender.getSelectedItem().toString();
            String breed = tfBreed.getText();
            double fee = Double.parseDouble(tfFee.getText());
            String extra1 = tfExtra1.getText();
            String extra2 = tfExtra2.getText();

            Pet pet;
            String species = cbSpecies.getSelectedItem().toString();
            if (species.equals("Dog")) {
                pet = new Dog(name, age, gender, breed, fee, extra1.equalsIgnoreCase("yes"), Integer.parseInt(extra2));
            } else if (species.equals("Cat")) {
                pet = new Cat(name, age, gender, breed, fee, Double.parseDouble(extra1), extra2.equalsIgnoreCase("yes"));
            } else {
                pet = new Bird(name, age, gender, breed, fee, extra1.equalsIgnoreCase("yes"), extra2.equalsIgnoreCase("yes"));
            }

            if (system.addPet(pet)) {
                taOutput.setText("Added: " + pet);
            } else {
                JOptionPane.showMessageDialog(this, "Shop is full!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // Deletes the pet whose ID is in the Pet ID field.
    // Error: shows a message if the ID is not a number or there is no pet with this ID.
    // Note: adopted pets can also be deleted.
    private void deletePet() {
        try {
            int id = Integer.parseInt(tfId.getText());
            if (system.removePet(id)) {
                taOutput.setText("Pet " + id + " deleted.");
            } else {
                JOptionPane.showMessageDialog(this, "Pet not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID.");
        }
    }

    // Searches by ID if the Pet ID field has a number and shows the pet, its care cost
    // and vaccinations. If the ID field is empty or not a number, it searches by the text
    // in the Name field instead.
    // Error: shows a message if there is no pet with the given ID.
    // Note: if both the ID and Name fields are empty, all pets are listed.
    private void searchPet() {
        try {
            int id = Integer.parseInt(tfId.getText());
            Pet pet = system.searchPet(id);
            taOutput.setText(pet + "\nCare Cost= " + pet.calculateCareCost() + " TL\nVaccinations= " + pet.getVaccinations());
        } catch (NumberFormatException ex) {
            // no ID given -> search by name
            taOutput.setText(system.searchPetsByName(tfName.getText()).toString());
        } catch (PetNotFoundException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // Shows all pets sorted by the option chosen in the Sort By combo box
    // (Name uses compareTo, Age and Fee use the comparator classes).
    // Note: the list is shown on one line in [ ] brackets. With no pets it shows [].
    private void sortPets() {
        String choice = cbSort.getSelectedItem().toString();
        if (choice.equals("Age")) {
            taOutput.setText(system.getSortedPets(new PetAgeComparator()).toString());
        } else if (choice.equals("Fee")) {
            taOutput.setText(system.getSortedPets(new PetFeeComparator()).toString());
        } else {
            taOutput.setText(system.getSortedPets(null).toString()); // by name
        }
    }

    // Adds a vaccination to the pet whose ID is in the Pet ID field.
    // Error: shows a message if the ID is not a number, a date is not in yyyy-MM-dd
    // format, or there is no pet with this ID.
    // Note: an empty vaccine name is accepted. The next due date can be before
    // the date given. No event is fired, so the log does not show it.
    private void addVaccine() {
        try {
            int id = Integer.parseInt(tfId.getText());
            LocalDate.parse(tfDateGiven.getText()); // check date format
            LocalDate.parse(tfNextDue.getText());
            Pet pet = system.searchPet(id);
            pet.addVaccination(new Vaccination(tfVaccine.getText(), tfDateGiven.getText(), tfNextDue.getText()));
            taOutput.setText("Vaccine added: " + pet);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID.");
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Date must be yyyy-MM-dd.");
        } catch (PetNotFoundException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
