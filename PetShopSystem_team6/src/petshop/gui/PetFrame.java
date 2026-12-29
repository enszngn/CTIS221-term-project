package petshop.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
import petshop.model.Bird;
import petshop.model.Cat;
import petshop.model.Dog;
import petshop.model.Pet;
import petshop.system.PetShopSystem;

/** Provides pet registration, search, deletion, display and sorting. */
public class PetFrame extends JFrame {

    private PetShopSystem system;

    private JPanel contentPane;

    private JComboBox<String> speciesCMB;

    private JComboBox<String> genderCMB;

    private JComboBox<String> sortCMB;

    private JTextField txtNewId;

    private JTextField txtName;

    private JTextField txtAge;

    private JTextField txtBreed;

    private JTextField txtFee;

    private JLabel lblExtra1;

    private JLabel lblExtra2;

    private JTextField txtExtra1;

    private JTextField txtExtra2;

    private JTextField txtId;

    private JTextField txtSearchName;

    private JLabel lblMsg;

    private JTextArea outputTA;

    public PetFrame(PetShopSystem system, MainFrame mainFrame) {
        this.system = system;
        setTitle("Pets");
        setBounds(100, 100, 940, 720);
        setResizable(false);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Pets");
        lblTitle.setBounds(20, 10, 480, 22);
        contentPane.add(lblTitle);
        lblTitle.setFont(lblTitle.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JButton btnBack = new JButton("Back to Menu");
        btnBack.setBounds(765, 10, 135, 28);
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showMain(PetFrame.this);
            }
        });
        contentPane.add(btnBack);
        JLabel lblAddSection = new JLabel("Add a new pet");
        lblAddSection.setBounds(20, 45, 360, 22);
        contentPane.add(lblAddSection);
        lblAddSection.setFont(lblAddSection.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JLabel lblNewId = new JLabel("Pet ID:");
        lblNewId.setBounds(20, 76, 220, 22);
        contentPane.add(lblNewId);
        txtNewId = new JTextField();
        txtNewId.setBounds(240, 76, 180, 24);
        contentPane.add(txtNewId);
        JLabel lblSpecies = new JLabel("Species:");
        lblSpecies.setBounds(20, 108, 220, 22);
        contentPane.add(lblSpecies);
        speciesCMB = new JComboBox<String>(new String[] {"Dog", "Cat", "Bird"});
        speciesCMB.setBounds(240, 108, 180, 24);
        contentPane.add(speciesCMB);
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(20, 140, 220, 22);
        contentPane.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(240, 140, 180, 24);
        contentPane.add(txtName);
        JLabel lblAge = new JLabel("Age (years):");
        lblAge.setBounds(20, 172, 220, 22);
        contentPane.add(lblAge);
        txtAge = new JTextField();
        txtAge.setBounds(240, 172, 180, 24);
        contentPane.add(txtAge);
        JLabel lblGender = new JLabel("Gender:");
        lblGender.setBounds(20, 204, 220, 22);
        contentPane.add(lblGender);
        genderCMB = new JComboBox<String>(new String[] {"Male", "Female"});
        genderCMB.setBounds(240, 204, 180, 24);
        contentPane.add(genderCMB);
        JLabel lblBreed = new JLabel("Breed:");
        lblBreed.setBounds(20, 236, 220, 22);
        contentPane.add(lblBreed);
        txtBreed = new JTextField();
        txtBreed.setBounds(240, 236, 180, 24);
        contentPane.add(txtBreed);
        JLabel lblFee = new JLabel("Adoption fee (TL):");
        lblFee.setBounds(20, 268, 220, 22);
        contentPane.add(lblFee);
        txtFee = new JTextField();
        txtFee.setBounds(240, 268, 180, 24);
        contentPane.add(txtFee);
        lblExtra1 = new JLabel();
        lblExtra1.setBounds(20, 300, 220, 22);
        contentPane.add(lblExtra1);
        txtExtra1 = new JTextField();
        txtExtra1.setBounds(240, 300, 180, 24);
        contentPane.add(txtExtra1);
        lblExtra2 = new JLabel();
        lblExtra2.setBounds(20, 332, 220, 22);
        contentPane.add(lblExtra2);
        txtExtra2 = new JTextField();
        txtExtra2.setBounds(240, 332, 180, 24);
        contentPane.add(txtExtra2);
        JButton btnAdd = new JButton("Add Pet");
        btnAdd.setBounds(240, 368, 180, 28);
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addPet();
            }
        });
        contentPane.add(btnAdd);
        JLabel lblManageSection = new JLabel("Find or delete a pet");
        lblManageSection.setBounds(475, 45, 360, 22);
        contentPane.add(lblManageSection);
        lblManageSection.setFont(lblManageSection.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JLabel lblId = new JLabel("Pet ID:");
        lblId.setBounds(475, 76, 220, 22);
        contentPane.add(lblId);
        txtId = new JTextField();
        txtId.setBounds(695, 76, 180, 24);
        contentPane.add(txtId);
        JButton btnSearch = new JButton("Search ID");
        btnSearch.setBounds(475, 108, 125, 28);
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchPet();
            }
        });
        contentPane.add(btnSearch);
        JButton btnDelete = new JButton("Delete ID");
        btnDelete.setBounds(605, 108, 125, 28);
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deletePet();
            }
        });
        contentPane.add(btnDelete);
        JLabel lblSearchName = new JLabel("Name contains:");
        lblSearchName.setBounds(475, 144, 220, 22);
        contentPane.add(lblSearchName);
        txtSearchName = new JTextField();
        txtSearchName.setBounds(695, 144, 180, 24);
        contentPane.add(txtSearchName);
        JButton btnSearchName = new JButton("Search Name");
        btnSearchName.setBounds(695, 176, 180, 28);
        btnSearchName.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchByName();
            }
        });
        contentPane.add(btnSearchName);
        JButton btnDisplay = new JButton("Display All");
        btnDisplay.setBounds(20, 410, 125, 28);
        btnDisplay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText("");
                outputTA.setText(system.displayPets());
                outputTA.setCaretPosition(0);
            }
        });
        contentPane.add(btnDisplay);
        JLabel lblSort = new JLabel("Sort by:");
        lblSort.setBounds(175, 412, 65, 22);
        contentPane.add(lblSort);
        sortCMB = new JComboBox<String>(new String[] {"Name", "Age"});
        sortCMB.setBounds(240, 412, 145, 24);
        contentPane.add(sortCMB);
        JButton btnSort = new JButton("Sort");
        btnSort.setBounds(390, 410, 95, 28);
        btnSort.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sortPets();
            }
        });
        contentPane.add(btnSort);
        lblMsg = new JLabel("");
        lblMsg.setBounds(20, 445, 895, 24);
        contentPane.add(lblMsg);
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 475, 895, 185);
        contentPane.add(scrollPane);

        outputTA = new JTextArea();
        outputTA.setEditable(false);
        outputTA.setLineWrap(true);
        outputTA.setWrapStyleWord(true);
        outputTA.setMargin(new java.awt.Insets(8, 8, 8, 8));
        scrollPane.setViewportView(outputTA);
        speciesCMB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changeLabels();
                txtExtra1.setText("");
                txtExtra2.setText("");
            }
        });
        changeLabels();
        refresh();
    }

    public void refresh() {
        lblMsg.setText("");
        outputTA.setText("");
        outputTA.setCaretPosition(0);
    }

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

    private void addPet() {
        lblMsg.setText(null);
        if (txtNewId.getText().trim().isEmpty() || txtName.getText().trim().isEmpty() || txtAge.getText().trim().isEmpty() || txtBreed.getText().trim().isEmpty() || txtFee.getText().trim().isEmpty() || txtExtra1.getText().trim().isEmpty() || txtExtra2.getText().trim().isEmpty()) {
            lblMsg.setText("Complete the fields for this operation.");
            return;
        }
        try {
            int id = Integer.parseInt(txtNewId.getText().trim());
            String name = txtName.getText().trim();
            int age = Integer.parseInt(txtAge.getText().trim());
            String gender = genderCMB.getSelectedItem().toString();
            String breed = txtBreed.getText().trim();
            double fee = Double.parseDouble(txtFee.getText().trim());
            String extra1 = txtExtra1.getText().trim();
            String extra2 = txtExtra2.getText().trim();

            Pet pet;
            String species = speciesCMB.getSelectedItem().toString();
            if (species.equals("Dog")) {
                pet = new Dog(id, name, age, gender, breed, fee, readYesNo(extra1), Integer.parseInt(extra2));
            } else if (species.equals("Cat")) {
                pet = new Cat(id, name, age, gender, breed, fee, Double.parseDouble(extra1), readYesNo(extra2));
            } else {
                pet = new Bird(id, name, age, gender, breed, fee, readYesNo(extra1), readYesNo(extra2));
            }

            if (system.addPet(pet)) {
                outputTA.setText("");
                lblMsg.setText("Pet added successfully.");
                outputTA.setCaretPosition(0);
                clear();
            } else {
                lblMsg.setText("This pet ID already exists.");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter valid numbers.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    private void deletePet() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            if (system.removePet(id)) {
                outputTA.setText("");
                lblMsg.setText("Pet " + id + " deleted.");
                outputTA.setCaretPosition(0);
            } else {
                lblMsg.setText("Pet not found.");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    private void searchPet() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            Pet p = system.searchPet(id);
            if (p == null) {
                lblMsg.setText("Pet not found.");
            } else {
                outputTA.setText(p.toString());
                outputTA.setCaretPosition(0);
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Enter a numeric pet ID, or use Search Name.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    private void searchByName() {
        lblMsg.setText("");
        try {
            outputTA.setText(system.displayPetsByName(txtSearchName.getText().trim()));
            outputTA.setCaretPosition(0);
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    private boolean readYesNo(String value) {
        if (value.equalsIgnoreCase("yes")) {
            return true;
        }
        if (value.equalsIgnoreCase("no")) {
            return false;
        }
        throw new IllegalArgumentException("Enter yes or no for the indicated field.");
    }

    private void sortPets() {
        lblMsg.setText(null);
        String choice = sortCMB.getSelectedItem().toString();
        if (choice.equals("Age")) {
            outputTA.setText(system.displaySortedPets(new PetAgeComparator()));
        } else {
            outputTA.setText(system.displaySortedPets(null));
        }
        outputTA.setCaretPosition(0);
    }

    private void clear() {
        txtNewId.setText(null);
        txtName.setText(null);
        txtAge.setText(null);
        txtBreed.setText(null);
        txtFee.setText(null);
        txtExtra1.setText(null);
        txtExtra2.setText(null);
    }
}
