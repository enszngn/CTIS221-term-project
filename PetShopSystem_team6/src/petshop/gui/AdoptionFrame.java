package petshop.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import petshop.exception.InvalidInputException;
import petshop.exception.PetAlreadyAdoptedException;
import petshop.exception.PetNotFoundException;
import petshop.model.Adoption;
import petshop.model.Pet;
import petshop.system.PetShopSystem;

// Frame for adopting pets.
public class AdoptionFrame extends JFrame {

    private PetShopSystem system;

    private JTextField tfCustomerId = new JTextField();
    private JComboBox<String> cbPets = new JComboBox<>();
    private JTextArea taOutput = new JTextArea(10, 50);

    // Builds the window: the form fields, the buttons and the text area,
    // and connects every button to its method with a lambda.
    // It also registers a lambda listener so the pet combo box is refilled after every event.
    public AdoptionFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Adoptions");

        JPanel pnlForm = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlForm.add(new JLabel("Customer ID:"));
        pnlForm.add(tfCustomerId);
        pnlForm.add(new JLabel("Pet:"));
        pnlForm.add(cbPets);

        JButton btnAdopt = new JButton("Adopt");
        JButton btnDisplay = new JButton("Display Adoptions");
        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btnAdopt);
        pnlButtons.add(btnDisplay);

        taOutput.setEditable(false);
        add(pnlForm, BorderLayout.NORTH);
        add(new JScrollPane(taOutput), BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);

        btnAdopt.addActionListener(e -> adopt());
        btnDisplay.addActionListener(e -> taOutput.setText(system.displayAdoptions()));

        // listener as a lambda: when pets change, the combo box is filled again
        system.addListener(e -> fillComboBox());
        fillComboBox();

        pack();
    }

    // Fills the pet combo box with "ID-Name" items for the pets that are not adopted.
    // Note: adopted pets disappear from the list after the PET_ADOPTED event.
    private void fillComboBox() {
        cbPets.removeAllItems();
        for (Pet p : system.getAvailablePets()) {
            cbPets.addItem(p.getPetId() + "-" + p.getName());
        }
    }

    // The customer in the Customer ID field adopts the pet selected in the combo box.
    // Error: shows a message if the customer ID is not a number, there is no pet in the
    // combo box, the customer is not found, or the pet is not found / already adopted.
    private void adopt() {
        try {
            int customerId = Integer.parseInt(tfCustomerId.getText());
            String selected = cbPets.getSelectedItem().toString();
            int petId = Integer.parseInt(selected.split("-")[0]); // "2-Karabas" -> 2

            Adoption a = system.adoptPet(customerId, petId);
            taOutput.setText("Adopted: " + a);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid customer ID.");
        } catch (NullPointerException ex) {
            JOptionPane.showMessageDialog(this, "There is no pet to adopt.");
        } catch (InvalidInputException | PetNotFoundException | PetAlreadyAdoptedException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
