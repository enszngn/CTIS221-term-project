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
import javax.swing.text.DefaultCaret;

import petshop.comparator.PetAgeComparator;
import petshop.comparator.PetFeeComparator;
import petshop.model.Bird;
import petshop.model.Cat;
import petshop.model.Dog;
import petshop.model.Pet;
import petshop.model.Vaccination;
import petshop.system.PetShopSystem;

// TODO: Auto-generated Javadoc
/**
 * The Class PetFrame.
 */
public class PetFrame extends JFrame {

    /** The system. */
    private PetShopSystem system;

    /** The content pane. */
    private JPanel contentPane;
    
    /** The species CMB. */
    private JComboBox<String> speciesCMB;
    
    /** The gender CMB. */
    private JComboBox<String> genderCMB;
    
    /** The sort CMB. */
    private JComboBox<String> sortCMB;
    
    /** The txt name. */
    private JTextField txtName;
    
    /** The txt age. */
    private JTextField txtAge;
    
    /** The txt breed. */
    private JTextField txtBreed;
    
    /** The txt fee. */
    private JTextField txtFee;
    
    /** The lbl extra 1. */
    private JLabel lblExtra1;
    
    /** The lbl extra 2. */
    private JLabel lblExtra2;
    
    /** The txt extra 1. */
    private JTextField txtExtra1;
    
    /** The txt extra 2. */
    private JTextField txtExtra2;
    
    /** The txt id. */
    private JTextField txtId;
    
    /** The txt vaccine. */
    private JTextField txtVaccine;
    
    /** The txt date given. */
    private JTextField txtDateGiven;
    
    /** The txt next due. */
    private JTextField txtNextDue;
    
    /** The lbl msg. */
    private JLabel lblMsg;
    
    /** The output TA. */
    private JTextArea outputTA;

    /**
     * Instantiates a new pet frame.
     *
     * @param system the system
     */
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
            @Override
            public void actionPerformed(ActionEvent e) {
                addPet();
            }
        });
        btnAdd.setText("Add");
        btnAdd.setBounds(10, 222, 115, 23);
        contentPane.add(btnAdd);

        JButton btnDelete = new JButton();
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deletePet();
            }
        });
        btnDelete.setText("Delete");
        btnDelete.setBounds(133, 222, 115, 23);
        contentPane.add(btnDelete);

        JButton btnSearch = new JButton();
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchPet();
            }
        });
        btnSearch.setText("Search");
        btnSearch.setBounds(256, 222, 115, 23);
        contentPane.add(btnSearch);

        JButton btnDisplay = new JButton();
        btnDisplay.addActionListener(new ActionListener() {
            @Override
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
            @Override
            public void actionPerformed(ActionEvent e) {
                sortPets();
            }
        });
        btnSort.setText("Sort");
        btnSort.setBounds(502, 222, 115, 23);
        contentPane.add(btnSort);

        JButton btnVaccine = new JButton();
        btnVaccine.addActionListener(new ActionListener() {
            @Override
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
        // keeps the view at the top when a long text is shown
        ((DefaultCaret) outputTA.getCaret()).setUpdatePolicy(DefaultCaret.NEVER_UPDATE);
        scrollPane.setViewportView(outputTA);

        speciesCMB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changeLabels();
            }
        });
        changeLabels();
    }

    /**
     * Change labels.
     */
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

    /**
     * Adds the pet.
     */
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
                outputTA.setText("Added:\n" + pet);
                clear();
            } else {
                lblMsg.setText("Shop is full!");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter valid numbers.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    /**
     * Delete pet.
     */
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

    /**
     * Search pet.
     */
    private void searchPet() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText());
            Pet pet = system.searchPet(id);
            outputTA.setText(pet + "\nCare Cost= " + pet.calculateCareCost() + " TL\n\nVaccinations:\n" + system.listToText(pet.getVaccinations()));
        } catch (NumberFormatException ex) {
            outputTA.setText(system.listToText(system.searchPetsByName(txtName.getText())));
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    /**
     * Sort pets.
     */
    private void sortPets() {
        lblMsg.setText(null);
        String choice = sortCMB.getSelectedItem().toString();
        if (choice.equals("Age")) {
            outputTA.setText(system.listToText(system.getSortedPets(new PetAgeComparator())));
        } else if (choice.equals("Fee")) {
            outputTA.setText(system.listToText(system.getSortedPets(new PetFeeComparator())));
        } else {
            outputTA.setText(system.listToText(system.getSortedPets(null)));
        }
    }

    /**
     * Adds the vaccine.
     */
    private void addVaccine() {
        lblMsg.setText(null);
        if (txtId.getText().isEmpty() || txtVaccine.getText().isEmpty() || txtDateGiven.getText().isEmpty() || txtNextDue.getText().isEmpty()) {
            lblMsg.setText("Please fill all of the fields");
            return;
        }
        try {
            int id = Integer.parseInt(txtId.getText());
            LocalDate.parse(txtDateGiven.getText());
            LocalDate.parse(txtNextDue.getText());
            system.addVaccination(id, new Vaccination(txtVaccine.getText(), txtDateGiven.getText(), txtNextDue.getText()));
            outputTA.setText("Vaccine added:\n" + system.searchPet(id));
            clear();
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        } catch (DateTimeParseException ex) {
            lblMsg.setText("Date must be yyyy-MM-dd.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    /**
     * Clear.
     */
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
