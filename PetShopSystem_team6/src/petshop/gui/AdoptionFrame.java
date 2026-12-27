package petshop.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import petshop.event.PetShopEvent;
import petshop.exception.InvalidInputException;
import petshop.exception.PetAlreadyAdoptedException;
import petshop.exception.PetNotFoundException;
import petshop.interfaces.PetShopListener;
import petshop.model.Adoption;
import petshop.system.PetShopSystem;

// Frame for adopting pets.
public class AdoptionFrame extends JFrame {

    private PetShopSystem system;

    private JPanel contentPane;
    private JTextField txtCustomerId;
    private JComboBox<String> petsCMB;
    private JLabel lblMsg;
    private JTextArea outputTA;

    // Creates the frame: the labels, the fields, the buttons and the text area.
    // It also registers a listener, so the combo box is filled again after every event.
    public AdoptionFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Adoptions");
        setBounds(100, 100, 596, 370);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblCustomerId = new JLabel();
        lblCustomerId.setText("Customer ID:");
        lblCustomerId.setBounds(10, 14, 200, 14);
        contentPane.add(lblCustomerId);

        txtCustomerId = new JTextField();
        txtCustomerId.setBounds(210, 11, 170, 22);
        contentPane.add(txtCustomerId);

        JLabel lblPets = new JLabel();
        lblPets.setText("Pet:");
        lblPets.setBounds(10, 43, 200, 14);
        contentPane.add(lblPets);

        petsCMB = new JComboBox<String>();
        petsCMB.setBounds(210, 40, 170, 22);
        contentPane.add(petsCMB);

        JButton btnAdopt = new JButton();
        btnAdopt.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                adopt();
            }
        });
        btnAdopt.setText("Adopt");
        btnAdopt.setBounds(10, 77, 150, 23);
        contentPane.add(btnAdopt);

        JButton btnDisplay = new JButton();
        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText(null);
                outputTA.setText(system.displayAdoptions());
            }
        });
        btnDisplay.setText("Display Adoptions");
        btnDisplay.setBounds(168, 77, 150, 23);
        contentPane.add(btnDisplay);

        lblMsg = new JLabel("");
        lblMsg.setBounds(10, 108, 560, 14);
        contentPane.add(lblMsg);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 130, 560, 190);
        contentPane.add(scrollPane);

        outputTA = new JTextArea();
        outputTA.setEditable(false);
        scrollPane.setViewportView(outputTA);

        // when data changes, the combo box is filled again
        system.addListener(new PetShopListener() {
            public void onPetShopEvent(PetShopEvent e) {
                fillComboBox();
            }
        });
        fillComboBox();
    }

    // Fills the pet combo box with "ID-Name" items for the pets that are not adopted.
    // Note: adopted pets disappear from the list after the PET_ADOPTED event.
    private void fillComboBox() {
        petsCMB.setModel(new DefaultComboBoxModel<String>(system.getAvailablePetNames()));
    }

    // The customer in the Customer ID field adopts the pet selected in the combo box.
    // Error: shows a message if the customer ID is not a number, there is no pet in the
    // combo box, the customer is not found, or the pet is not found / already adopted.
    private void adopt() {
        lblMsg.setText(null);
        if (txtCustomerId.getText().isEmpty()) {
            lblMsg.setText("Please fill all of the fields");
            return;
        }
        if (petsCMB.getSelectedItem() == null) {
            lblMsg.setText("There is no pet to adopt.");
            return;
        }
        try {
            int customerId = Integer.parseInt(txtCustomerId.getText());
            String selected = petsCMB.getSelectedItem().toString();
            int petId = Integer.parseInt(selected.split("-")[0]); // "2-Karabas" -> 2

            Adoption a = system.adoptPet(customerId, petId);
            outputTA.setText("Adopted: " + a);
            clear();
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid customer ID.");
        } catch (InvalidInputException ex) {
            lblMsg.setText(ex.getMessage());
        } catch (PetNotFoundException ex) {
            lblMsg.setText(ex.getMessage());
        } catch (PetAlreadyAdoptedException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    // Clears the text fields.
    private void clear() {
        txtCustomerId.setText(null);
    }
}
