package petshop.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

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

    private JPanel contentPane;
    private JComboBox<String> speciesCMB;
    private JComboBox<String> genderCMB;
    private JComboBox<String> sortCMB;
    private JTextField txtName;
    private JTextField txtAge;
    private JTextField txtBreed;
    private JTextField txtFee;
    private JLabel lblExtra1;
    private JLabel lblExtra2;
    private JTextField txtExtra1;
    private JTextField txtExtra2;
    private JTextField txtId;
    private JTextField txtVaccine;
    private JTextField txtDateGiven;
    private JTextField txtNextDue;
    private JLabel lblMsg;
    private JTextArea outputTA;

    // Creates the frame: the labels, the fields, the buttons and the text area.
    public PetFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Pets");
        setBounds(100, 100, 796, 515);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblSpecies = new JLabel();
        lblSpecies.setText("Species:");
        lblSpecies.setBounds(10, 14, 215, 14);
        contentPane.add(lblSpecies);

        speciesCMB = new JComboBox<String>(new String[] {"Dog", "Cat", "Bird"});
        speciesCMB.setBounds(225, 11, 150, 22);
        contentPane.add(speciesCMB);

        JLabel lblName = new JLabel();
        lblName.setText("Name:");
        lblName.setBounds(10, 43, 215, 14);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(225, 40, 150, 22);
        contentPane.add(txtName);

        JLabel lblAge = new JLabel();
        lblAge.setText("Age:");
        lblAge.setBounds(10, 72, 215, 14);
        contentPane.add(lblAge);

        txtAge = new JTextField();
        txtAge.setBounds(225, 69, 150, 22);
        contentPane.add(txtAge);

        JLabel lblGender = new JLabel();
        lblGender.setText("Gender:");
        lblGender.setBounds(10, 101, 215, 14);
        contentPane.add(lblGender);

        genderCMB = new JComboBox<String>(new String[] {"Male", "Female"});
        genderCMB.setBounds(225, 98, 150, 22);
        contentPane.add(genderCMB);

        JLabel lblBreed = new JLabel();
        lblBreed.setText("Breed:");
        lblBreed.setBounds(10, 130, 215, 14);
        contentPane.add(lblBreed);

        txtBreed = new JTextField();
        txtBreed.setBounds(225, 127, 150, 22);
        contentPane.add(txtBreed);

        JLabel lblFee = new JLabel();
        lblFee.setText("Adoption Fee:");
        lblFee.setBounds(10, 159, 215, 14);
        contentPane.add(lblFee);

        txtFee = new JTextField();
        txtFee.setBounds(225, 156, 150, 22);
        contentPane.add(txtFee);

        lblExtra1 = new JLabel();
        lblExtra1.setBounds(10, 188, 215, 14);
        contentPane.add(lblExtra1);

        txtExtra1 = new JTextField();
        txtExtra1.setBounds(225, 185, 150, 22);
        contentPane.add(txtExtra1);

        lblExtra2 = new JLabel();
        lblExtra2.setBounds(395, 14, 215, 14);
        contentPane.add(lblExtra2);

        txtExtra2 = new JTextField();
        txtExtra2.setBounds(610, 11, 150, 22);
        contentPane.add(txtExtra2);

        JLabel lblId = new JLabel();
        lblId.setText("Pet ID (delete / search / vaccine):");
        lblId.setBounds(395, 43, 215, 14);
        contentPane.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(610, 40, 150, 22);
        contentPane.add(txtId);

        JLabel lblVaccine = new JLabel();
        lblVaccine.setText("Vaccine Name:");
        lblVaccine.setBounds(395, 72, 215, 14);
        contentPane.add(lblVaccine);

        txtVaccine = new JTextField();
        txtVaccine.setBounds(610, 69, 150, 22);
        contentPane.add(txtVaccine);

        JLabel lblDateGiven = new JLabel();
        lblDateGiven.setText("Date Given (yyyy-MM-dd):");
        lblDateGiven.setBounds(395, 101, 215, 14);
        contentPane.add(lblDateGiven);

        txtDateGiven = new JTextField();
        txtDateGiven.setBounds(610, 98, 150, 22);
        contentPane.add(txtDateGiven);

        JLabel lblNextDue = new JLabel();
        lblNextDue.setText("Next Due Date (yyyy-MM-dd):");
        lblNextDue.setBounds(395, 130, 215, 14);
        contentPane.add(lblNextDue);

        txtNextDue = new JTextField();
        txtNextDue.setBounds(610, 127, 150, 22);
        contentPane.add(txtNextDue);

        JLabel lblSort = new JLabel();
        lblSort.setText("Sort By:");
        lblSort.setBounds(395, 159, 215, 14);
        contentPane.add(lblSort);

        sortCMB = new JComboBox<String>(new String[] {"Name", "Age", "Fee"});
        sortCMB.setBounds(610, 156, 150, 22);
        contentPane.add(sortCMB);

        JButton btnAdd = new JButton();
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addPet();
            }
        });
        btnAdd.setText("Add");
        btnAdd.setBounds(10, 222, 115, 23);
        contentPane.add(btnAdd);

        JButton btnDelete = new JButton();
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deletePet();
            }
        });
        btnDelete.setText("Delete");
        btnDelete.setBounds(133, 222, 115, 23);
        contentPane.add(btnDelete);

        JButton btnSearch = new JButton();
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchPet();
            }
        });
        btnSearch.setText("Search");
        btnSearch.setBounds(256, 222, 115, 23);
        contentPane.add(btnSearch);

        JButton btnDisplay = new JButton();
        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText(null);
                outputTA.setText(system.displayPets());
            }
        });
        btnDisplay.setText("Display");
        btnDisplay.setBounds(379, 222, 115, 23);
        contentPane.add(btnDisplay);

        JButton btnSort = new JButton();
        btnSort.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                sortPets();
            }
        });
        btnSort.setText("Sort");
        btnSort.setBounds(502, 222, 115, 23);
        contentPane.add(btnSort);

        JButton btnVaccine = new JButton();
        btnVaccine.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addVaccine();
            }
        });
        btnVaccine.setText("Add Vaccine");
        btnVaccine.setBounds(625, 222, 115, 23);
        contentPane.add(btnVaccine);

        lblMsg = new JLabel("");
        lblMsg.setBounds(10, 253, 760, 14);
        contentPane.add(lblMsg);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 275, 760, 190);
        contentPane.add(scrollPane);

        outputTA = new JTextArea();
        outputTA.setEditable(false);
        scrollPane.setViewportView(outputTA);

        speciesCMB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                changeLabels();
            }
        });
        changeLabels();
    }

    // Changes the labels of the last two fields when the species combo box changes
    // (Dog: trained / walk minutes, Cat: hair length / neutered, Bird: can fly / can talk).
    // Note: the old text in the fields is not cleared.
    private void changeLabels() {
        String species = speciesCMB.getSelectedItem().toString();
        if (species.equals("Dog")) {
            lblExtra1.setText("Trained (yes/no):");
            lblExtra2.setText("Daily Walk Minutes:");
        } else if (species.equals("Cat")) {
            lblExtra1.setText("Hair Length (cm):");
            lblExtra2.setText("Neutered (yes/no):");
        } else {
            lblExtra1.setText("Can Fly (yes/no):");
            lblExtra2.setText("Can Talk (yes/no):");
        }
    }

    // Reads the form, creates a Dog, Cat or Bird and adds it through the system.
    // Error: shows a message if a field is empty, if age, fee, walk minutes or hair length is not a number,
    // if the system rejects the data (InvalidInputException), or if the shop is full.
    // Note: for yes/no fields, only "yes" (any case) means true; anything else,
    // even "y", means false. Decimals must use a dot (10.5), not a comma.
    private void addPet() {
        lblMsg.setText(null);
        if (txtName.getText().isEmpty() || txtAge.getText().isEmpty() || txtBreed.getText().isEmpty() || txtFee.getText().isEmpty() || txtExtra1.getText().isEmpty() || txtExtra2.getText().isEmpty()) {
            lblMsg.setText("Please fill all of the fields");
            return;
        }
        try {
            String name = txtName.getText();
            int age = Integer.parseInt(txtAge.getText());
            String gender = genderCMB.getSelectedItem().toString();
            String breed = txtBreed.getText();
            double fee = Double.parseDouble(txtFee.getText());
            String extra1 = txtExtra1.getText();
            String extra2 = txtExtra2.getText();

            Pet pet;
            String species = speciesCMB.getSelectedItem().toString();
            if (species.equals("Dog")) {
                pet = new Dog(name, age, gender, breed, fee, extra1.equalsIgnoreCase("yes"), Integer.parseInt(extra2));
            } else if (species.equals("Cat")) {
                pet = new Cat(name, age, gender, breed, fee, Double.parseDouble(extra1), extra2.equalsIgnoreCase("yes"));
            } else {
                pet = new Bird(name, age, gender, breed, fee, extra1.equalsIgnoreCase("yes"), extra2.equalsIgnoreCase("yes"));
            }

            if (system.addPet(pet)) {
                outputTA.setText("Added: " + pet);
                clear();
            } else {
                lblMsg.setText("Shop is full!");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter valid numbers.");
        } catch (InvalidInputException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    // Deletes the pet whose ID is in the Pet ID field.
    // Error: shows a message if the ID is not a number or there is no pet with this ID.
    // Note: adopted pets can also be deleted.
    private void deletePet() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText());
            if (system.removePet(id)) {
                outputTA.setText("Pet " + id + " deleted.");
            } else {
                lblMsg.setText("Pet not found.");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        }
    }

    // Searches by ID if the Pet ID field has a number and shows the pet, its care cost
    // and vaccinations. If the ID field is empty or not a number, it searches by the text
    // in the Name field instead.
    // Error: shows a message if there is no pet with the given ID.
    // Note: if both the ID and Name fields are empty, all pets are listed.
    private void searchPet() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText());
            Pet pet = system.searchPet(id);
            outputTA.setText(pet + "\nCare Cost= " + pet.calculateCareCost() + " TL\nVaccinations= " + pet.getVaccinations());
        } catch (NumberFormatException ex) {
            // no ID given -> search by name
            outputTA.setText(system.searchPetsByName(txtName.getText()).toString());
        } catch (PetNotFoundException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    // Shows all pets sorted by the option chosen in the Sort By combo box
    // (Name uses compareTo, Age and Fee use the comparator classes).
    // Note: the list is shown on one line in [ ] brackets. With no pets it shows [].
    private void sortPets() {
        lblMsg.setText(null);
        String choice = sortCMB.getSelectedItem().toString();
        if (choice.equals("Age")) {
            outputTA.setText(system.getSortedPets(new PetAgeComparator()).toString());
        } else if (choice.equals("Fee")) {
            outputTA.setText(system.getSortedPets(new PetFeeComparator()).toString());
        } else {
            outputTA.setText(system.getSortedPets(null).toString()); // by name
        }
    }

    // Adds a vaccination to the pet whose ID is in the Pet ID field.
    // Error: shows a message if a field is empty, the ID is not a number, a date is not
    // in yyyy-MM-dd format, or there is no pet with this ID.
    // Note: the next due date can be before the date given.
    private void addVaccine() {
        lblMsg.setText(null);
        if (txtId.getText().isEmpty() || txtVaccine.getText().isEmpty() || txtDateGiven.getText().isEmpty() || txtNextDue.getText().isEmpty()) {
            lblMsg.setText("Please fill all of the fields");
            return;
        }
        try {
            int id = Integer.parseInt(txtId.getText());
            LocalDate.parse(txtDateGiven.getText()); // check date format
            LocalDate.parse(txtNextDue.getText());
            system.addVaccination(id, new Vaccination(txtVaccine.getText(), txtDateGiven.getText(), txtNextDue.getText()));
            outputTA.setText("Vaccine added: " + system.searchPet(id));
            clear();
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        } catch (DateTimeParseException ex) {
            lblMsg.setText("Date must be yyyy-MM-dd.");
        } catch (PetNotFoundException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    // Clears the text fields.
    private void clear() {
        txtName.setText(null);
        txtAge.setText(null);
        txtBreed.setText(null);
        txtFee.setText(null);
        txtExtra1.setText(null);
        txtExtra2.setText(null);
        txtVaccine.setText(null);
        txtDateGiven.setText(null);
        txtNextDue.setText(null);
    }
}
