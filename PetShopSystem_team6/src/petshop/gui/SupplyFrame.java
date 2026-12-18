package petshop.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import petshop.comparator.SupplyPriceComparator;
import petshop.exception.InvalidInputException;
import petshop.model.Food;
import petshop.model.Litter;
import petshop.model.Supply;
import petshop.model.Toy;
import petshop.system.PetShopSystem;

// Frame for supplies: add, delete, search, display, restock, low stock, sort.
public class SupplyFrame extends JFrame {

    private PetShopSystem system;

    private JComboBox<String> cbCategory = new JComboBox<>(new String[] {"Food", "Litter", "Toy"});
    private JTextField tfName = new JTextField();
    private JTextField tfPrice = new JTextField();
    private JTextField tfStock = new JTextField();
    private JLabel lbExtra1 = new JLabel();
    private JLabel lbExtra2 = new JLabel();
    private JLabel lbExtra3 = new JLabel();
    private JTextField tfExtra1 = new JTextField();
    private JTextField tfExtra2 = new JTextField();
    private JTextField tfExtra3 = new JTextField();
    private JTextField tfId = new JTextField();
    private JTextField tfAmount = new JTextField();
    private JTextArea taOutput = new JTextArea(12, 60);

    // Builds the window: the form fields, the buttons and the text area,
    // and connects every button to its method with a lambda.
    public SupplyFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Supplies");

        JPanel pnlForm = new JPanel(new GridLayout(0, 2, 5, 5));
        pnlForm.add(new JLabel("Category:"));
        pnlForm.add(cbCategory);
        pnlForm.add(new JLabel("Name:"));
        pnlForm.add(tfName);
        pnlForm.add(new JLabel("Price:"));
        pnlForm.add(tfPrice);
        pnlForm.add(new JLabel("Stock:"));
        pnlForm.add(tfStock);
        pnlForm.add(lbExtra1);
        pnlForm.add(tfExtra1);
        pnlForm.add(lbExtra2);
        pnlForm.add(tfExtra2);
        pnlForm.add(lbExtra3);
        pnlForm.add(tfExtra3);
        pnlForm.add(new JLabel("Supply ID (delete / search / restock):"));
        pnlForm.add(tfId);
        pnlForm.add(new JLabel("Amount (restock / low stock limit):"));
        pnlForm.add(tfAmount);

        JButton btnAdd = new JButton("Add");
        JButton btnDelete = new JButton("Delete");
        JButton btnSearch = new JButton("Search");
        JButton btnDisplay = new JButton("Display");
        JButton btnRestock = new JButton("Restock");
        JButton btnLowStock = new JButton("Low Stock");
        JButton btnSort = new JButton("Sort by Price");
        JPanel pnlButtons = new JPanel();
        pnlButtons.add(btnAdd);
        pnlButtons.add(btnDelete);
        pnlButtons.add(btnSearch);
        pnlButtons.add(btnDisplay);
        pnlButtons.add(btnRestock);
        pnlButtons.add(btnLowStock);
        pnlButtons.add(btnSort);

        taOutput.setEditable(false);
        add(pnlForm, BorderLayout.NORTH);
        add(new JScrollPane(taOutput), BorderLayout.CENTER);
        add(pnlButtons, BorderLayout.SOUTH);

        cbCategory.addActionListener(e -> changeLabels());
        changeLabels();

        btnAdd.addActionListener(e -> addSupply());
        btnDelete.addActionListener(e -> deleteSupply());
        btnSearch.addActionListener(e -> searchSupply());
        btnDisplay.addActionListener(e -> taOutput.setText(system.displaySupplies()));
        btnRestock.addActionListener(e -> restock());
        btnLowStock.addActionListener(e -> lowStock());
        btnSort.addActionListener(e -> sortByPrice());

        pack();
    }

    // Changes the labels of the extra fields when the category combo box changes.
    // The third field is used only for Food and is disabled for Litter and Toy.
    private void changeLabels() {
        String category = cbCategory.getSelectedItem().toString();
        if (category.equals("Food")) {
            lbExtra1.setText("Weight (kg):");
            lbExtra2.setText("Expiration Date (yyyy-MM-dd):");
            lbExtra3.setText("Target Animal:");
            tfExtra3.setEnabled(true);
        } else if (category.equals("Litter")) {
            lbExtra1.setText("Weight (kg):");
            lbExtra2.setText("Material Type:");
            lbExtra3.setText("-");
            tfExtra3.setEnabled(false);
        } else {
            lbExtra1.setText("Material:");
            lbExtra2.setText("Recommended Animal:");
            lbExtra3.setText("-");
            tfExtra3.setEnabled(false);
        }
    }

    // Reads the form, creates a Food, Litter or Toy and adds it through the system.
    // Error: shows a message if price, stock or weight is not a number, the Food
    // expiration date is not yyyy-MM-dd, or the system rejects the data.
    // Note: an already expired Food can be added (but not sold). Empty material /
    // animal fields are accepted.
    private void addSupply() {
        try {
            String name = tfName.getText();
            double price = Double.parseDouble(tfPrice.getText());
            int stock = Integer.parseInt(tfStock.getText());

            Supply supply;
            String category = cbCategory.getSelectedItem().toString();
            if (category.equals("Food")) {
                LocalDate.parse(tfExtra2.getText()); // check date format
                supply = new Food(name, price, stock, Double.parseDouble(tfExtra1.getText()), tfExtra2.getText(), tfExtra3.getText());
            } else if (category.equals("Litter")) {
                supply = new Litter(name, price, stock, Double.parseDouble(tfExtra1.getText()), tfExtra2.getText());
            } else {
                supply = new Toy(name, price, stock, tfExtra1.getText(), tfExtra2.getText());
            }

            system.addSupply(supply);
            taOutput.setText("Added: " + supply);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Date must be yyyy-MM-dd.");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // Deletes the supply whose ID is in the Supply ID field.
    // Error: shows a message if the ID is not a number or there is no supply with this ID.
    private void deleteSupply() {
        try {
            int id = Integer.parseInt(tfId.getText());
            if (system.removeSupply(id)) {
                taOutput.setText("Supply " + id + " deleted.");
            } else {
                JOptionPane.showMessageDialog(this, "Supply not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID.");
        }
    }

    // Shows the supply whose ID is in the Supply ID field and its inventory value.
    // Error: shows a message if the ID is not a number or the supply is not found.
    private void searchSupply() {
        try {
            Supply s = system.searchSupply(Integer.parseInt(tfId.getText()));
            if (s == null) {
                JOptionPane.showMessageDialog(this, "Supply not found.");
            } else {
                taOutput.setText(s + "\nInventory Value= " + s.getInventoryValue() + " TL");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid ID.");
        }
    }

    // Adds the number in the Amount field to the stock of the supply in the Supply ID field.
    // Error: shows a message if a field is not a number, the supply is not found, or
    // the amount is 0 or negative.
    private void restock() {
        try {
            int id = Integer.parseInt(tfId.getText());
            int amount = Integer.parseInt(tfAmount.getText());
            system.restockSupply(id, amount);
            taOutput.setText("Restocked: " + system.searchSupply(id));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
        } catch (InvalidInputException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // Shows the supplies whose stock is less than or equal to the number in the Amount field.
    // Error: shows a message if the amount is not a number.
    // Note: with no matching supply it shows [].
    private void lowStock() {
        try {
            int limit = Integer.parseInt(tfAmount.getText());
            taOutput.setText(system.getLowStockSupplies(limit).toString());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount.");
        }
    }

    // Shows all supplies sorted by price, cheapest first (SupplyPriceComparator).
    // Note: the system's own data is not changed; only a copy is sorted.
    private void sortByPrice() {
        ArrayList<Supply> list = system.getAllSupplies();
        list.sort(new SupplyPriceComparator());
        taOutput.setText(list.toString());
    }
}
