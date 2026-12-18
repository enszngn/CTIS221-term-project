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

import petshop.exception.InsufficientStockException;
import petshop.exception.InvalidInputException;
import petshop.model.Sale;
import petshop.model.Supply;
import petshop.system.PetShopSystem;

// Frame for selling supplies.
public class SaleFrame extends JFrame {

    private PetShopSystem system;

    private JTextField tfCustomerId = new JTextField();
    private JComboBox<String> cbSupplies = new JComboBox<>();
    private JTextField tfQuantity = new JTextField();
    private JTextArea taOutput = new JTextArea(10, 50);

    // Builds the window: the form fields, the buttons and the text area,
    // and connects every button to its method with a lambda.
    // It also registers a lambda listener so the supply combo box is refilled after every event.
    public SaleFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Sales");

        JPanel pnlForm = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlForm.add(new JLabel("Customer ID:"));
        pnlForm.add(tfCustomerId);
        pnlForm.add(new JLabel("Supply:"));
        pnlForm.add(cbSupplies);
        pnlForm.add(new JLabel("Quantity:"));
        pnlForm.add(tfQuantity);

        JButton btnSell = new JButton("Sell");
        JButton btnDisplay = new JButton("Display Sales");
        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btnSell);
        pnlButtons.add(btnDisplay);

        taOutput.setEditable(false);
        add(pnlForm, BorderLayout.NORTH);
        add(new JScrollPane(taOutput), BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);

        btnSell.addActionListener(e -> sell());
        btnDisplay.addActionListener(e -> taOutput.setText(system.displaySales()));

        // listener as a lambda: when supplies change, the combo box is filled again
        system.addListener(e -> fillComboBox());
        fillComboBox();

        pack();
    }

    // Fills the supply combo box with "ID-Name" items for every supply.
    // Note: it runs after every event, even events not about supplies.
    // The selected item goes back to the first one.
    private void fillComboBox() {
        cbSupplies.removeAllItems();
        for (Supply s : system.getAllSupplies()) {
            cbSupplies.addItem(s.getSupplyId() + "-" + s.getName());
        }
    }

    // Sells the selected supply to the customer in the Customer ID field.
    // The supply ID is taken from the part before "-" in the combo box item.
    // Error: shows a message if the ID or quantity is not a number, there is no supply
    // in the combo box, the system rejects the sale (unknown customer, quantity 0 or
    // negative, expired food), or there is not enough stock.
    // Note: supply names that contain "-" still work, because only the first part is used.
    private void sell() {
        try {
            int customerId = Integer.parseInt(tfCustomerId.getText());
            String selected = cbSupplies.getSelectedItem().toString();
            int supplyId = Integer.parseInt(selected.split("-")[0]); // "3-Cat Food" -> 3
            int quantity = Integer.parseInt(tfQuantity.getText());

            Sale sale = system.sellSupply(customerId, supplyId, quantity);
            taOutput.setText("Sold: " + sale);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        } catch (NullPointerException ex) {
            JOptionPane.showMessageDialog(this, "There is no supply to sell.");
        } catch (InvalidInputException | InsufficientStockException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}
