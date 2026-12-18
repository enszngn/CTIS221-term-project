package petshop.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import petshop.exception.InvalidInputException;
import petshop.model.Customer;
import petshop.system.PetShopSystem;

// Frame for customers: add, delete, search, display.
public class CustomerFrame extends JFrame {

    private PetShopSystem system;

    private JTextField tfFirstName = new JTextField();
    private JTextField tfLastName = new JTextField();
    private JTextField tfPhone = new JTextField();
    private JTextField tfEmail = new JTextField();
    private JTextField tfId = new JTextField();
    private JTextArea taOutput = new JTextArea(10, 50);

    // Builds the window: the form fields, the buttons and the text area,
    // and connects every button to its method with a lambda.
    public CustomerFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Customers");

        JPanel pnlForm = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlForm.add(new JLabel("First Name:"));
        pnlForm.add(tfFirstName);
        pnlForm.add(new JLabel("Last Name:"));
        pnlForm.add(tfLastName);
        pnlForm.add(new JLabel("Phone:"));
        pnlForm.add(tfPhone);
        pnlForm.add(new JLabel("E-mail:"));
        pnlForm.add(tfEmail);
        pnlForm.add(new JLabel("Customer ID (delete / search):"));
        pnlForm.add(tfId);

        JButton btnAdd = new JButton("Add");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnDisplay = new JButton("Display");
        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btnAdd);
        pnlButtons.add(btnDelete);
        pnlButtons.add(btnSearch);
        pnlButtons.add(btnDisplay);

        taOutput.setEditable(false);
        add(pnlForm, BorderLayout.NORTH);
        add(new JScrollPane(taOutput), BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addCustomer());
        btnDelete.addActionListener(e -> deleteCustomer());
        btnSearch.addActionListener(e -> searchCustomer());
        btnDisplay.addActionListener(e -> taOutput.setText(system.displayCustomers()));

        pack();
    }

    // Creates a customer from the form and adds it through the system.
    // Error: shows a message if the system rejects the data (empty name/phone, e-mail
    // without '@') or the e-mail is already registered.
    // Note: the phone can contain letters; it is not checked.
    private void addCustomer() {
        try {
            Customer c = new Customer(tfFirstName.getText(), tfLastName.getText(), tfPhone.getText(), tfEmail.getText());
            if (system.addCustomer(c)) {
                taOutput.setText("Added: " + c);
            } else {
                JOptionPane.showMessageDialog(this, "This e-mail is already registered.");
            }
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // Deletes the customer whose ID is in the Customer ID field.
    // Error: shows a message if the ID is not a number or the customer is not found.
    // Note: no event is fired, so the main log does not show the deletion.
    private void deleteCustomer() {
        try {
            int id = Integer.parseInt(tfId.getText());
            if (system.removeCustomer(id)) {
                taOutput.setText("Customer " + id + " deleted.");
            } else {
                JOptionPane.showMessageDialog(this, "Customer not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID.");
        }
    }

    // Shows the customer whose ID is in the Customer ID field.
    // Error: shows a message if the ID is not a number or the customer is not found.
    private void searchCustomer() {
        try {
            Customer c = system.searchCustomer(Integer.parseInt(tfId.getText()));
            if (c == null) {
                JOptionPane.showMessageDialog(this, "Customer not found.");
            } else {
                taOutput.setText(c.toString());
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID.");
        }
    }
}
