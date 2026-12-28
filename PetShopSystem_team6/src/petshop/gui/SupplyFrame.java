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

import petshop.comparator.SupplyPriceComparator;
import petshop.model.Food;
import petshop.model.Litter;
import petshop.model.Supply;
import petshop.model.Toy;
import petshop.system.PetShopSystem;

// TODO: Auto-generated Javadoc
/**
 * The Class SupplyFrame.
 */
public class SupplyFrame extends JFrame {

    /** The system. */
    private PetShopSystem system;

    /** The content pane. */
    private JPanel contentPane;
    
    /** The category CMB. */
    private JComboBox<String> categoryCMB;
    
    /** The txt name. */
    private JTextField txtName;
    
    /** The txt price. */
    private JTextField txtPrice;
    
    /** The txt stock. */
    private JTextField txtStock;
    
    /** The lbl extra 1. */
    private JLabel lblExtra1;
    
    /** The lbl extra 2. */
    private JLabel lblExtra2;
    
    /** The lbl extra 3. */
    private JLabel lblExtra3;
    
    /** The txt extra 1. */
    private JTextField txtExtra1;
    
    /** The txt extra 2. */
    private JTextField txtExtra2;
    
    /** The txt extra 3. */
    private JTextField txtExtra3;
    
    /** The txt id. */
    private JTextField txtId;
    
    /** The txt amount. */
    private JTextField txtAmount;
    
    /** The lbl msg. */
    private JLabel lblMsg;
    
    /** The output TA. */
    private JTextArea outputTA;

    /**
     * Instantiates a new supply frame.
     *
     * @param system the system
     */
    public SupplyFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Supplies");
        setBounds(100, 100, 868, 457);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblCategory = new JLabel();
        lblCategory.setText("Category:");
        lblCategory.setBounds(10, 14, 235, 14);
        contentPane.add(lblCategory);

        categoryCMB = new JComboBox<String>(new String[] {"Food", "Litter", "Toy"});
        categoryCMB.setBounds(245, 11, 140, 22);
        contentPane.add(categoryCMB);

        JLabel lblName = new JLabel();
        lblName.setText("Name:");
        lblName.setBounds(10, 43, 235, 14);
        contentPane.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(245, 40, 140, 22);
        contentPane.add(txtName);

        JLabel lblPrice = new JLabel();
        lblPrice.setText("Price:");
        lblPrice.setBounds(10, 72, 235, 14);
        contentPane.add(lblPrice);

        txtPrice = new JTextField();
        txtPrice.setBounds(245, 69, 140, 22);
        contentPane.add(txtPrice);

        JLabel lblStock = new JLabel();
        lblStock.setText("Stock:");
        lblStock.setBounds(10, 101, 235, 14);
        contentPane.add(lblStock);

        txtStock = new JTextField();
        txtStock.setBounds(245, 98, 140, 22);
        contentPane.add(txtStock);

        lblExtra1 = new JLabel();
        lblExtra1.setBounds(10, 130, 235, 14);
        contentPane.add(lblExtra1);

        txtExtra1 = new JTextField();
        txtExtra1.setBounds(245, 127, 140, 22);
        contentPane.add(txtExtra1);

        lblExtra2 = new JLabel();
        lblExtra2.setBounds(405, 14, 235, 14);
        contentPane.add(lblExtra2);

        txtExtra2 = new JTextField();
        txtExtra2.setBounds(640, 11, 140, 22);
        contentPane.add(txtExtra2);

        lblExtra3 = new JLabel();
        lblExtra3.setBounds(405, 43, 235, 14);
        contentPane.add(lblExtra3);

        txtExtra3 = new JTextField();
        txtExtra3.setBounds(640, 40, 140, 22);
        contentPane.add(txtExtra3);

        JLabel lblId = new JLabel();
        lblId.setText("Supply ID (delete / search / restock):");
        lblId.setBounds(405, 72, 235, 14);
        contentPane.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(640, 69, 140, 22);
        contentPane.add(txtId);

        JLabel lblAmount = new JLabel();
        lblAmount.setText("Amount (restock / low stock limit):");
        lblAmount.setBounds(405, 101, 235, 14);
        contentPane.add(lblAmount);

        txtAmount = new JTextField();
        txtAmount.setBounds(640, 98, 140, 22);
        contentPane.add(txtAmount);

        JButton btnAdd = new JButton();
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addSupply();
            }
        });
        btnAdd.setText("Add");
        btnAdd.setBounds(10, 164, 112, 23);
        contentPane.add(btnAdd);

        JButton btnDelete = new JButton();
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSupply();
            }
        });
        btnDelete.setText("Delete");
        btnDelete.setBounds(130, 164, 112, 23);
        contentPane.add(btnDelete);

        JButton btnSearch = new JButton();
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchSupply();
            }
        });
        btnSearch.setText("Search");
        btnSearch.setBounds(250, 164, 112, 23);
        contentPane.add(btnSearch);

        JButton btnDisplay = new JButton();
        btnDisplay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText(null);
                outputTA.setText(system.displaySupplies());
            }
        });
        btnDisplay.setText("Display");
        btnDisplay.setBounds(370, 164, 112, 23);
        contentPane.add(btnDisplay);

        JButton btnRestock = new JButton();
        btnRestock.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                restock();
            }
        });
        btnRestock.setText("Restock");
        btnRestock.setBounds(490, 164, 112, 23);
        contentPane.add(btnRestock);

        JButton btnLowStock = new JButton();
        btnLowStock.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lowStock();
            }
        });
        btnLowStock.setText("Low Stock");
        btnLowStock.setBounds(610, 164, 112, 23);
        contentPane.add(btnLowStock);

        JButton btnSort = new JButton();
        btnSort.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sortByPrice();
            }
        });
        btnSort.setText("Sort by Price");
        btnSort.setBounds(730, 164, 112, 23);
        contentPane.add(btnSort);

        lblMsg = new JLabel("");
        lblMsg.setBounds(10, 195, 832, 14);
        contentPane.add(lblMsg);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 217, 832, 190);
        contentPane.add(scrollPane);

        outputTA = new JTextArea();
        outputTA.setEditable(false);
        // keeps the view at the top when a long text is shown
        ((DefaultCaret) outputTA.getCaret()).setUpdatePolicy(DefaultCaret.NEVER_UPDATE);
        scrollPane.setViewportView(outputTA);

        categoryCMB.addActionListener(new ActionListener() {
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
        String category = categoryCMB.getSelectedItem().toString();
        if (category.equals("Food")) {
            lblExtra1.setText("Weight (kg):");
            lblExtra2.setText("Expiration Date (yyyy-MM-dd):");
            lblExtra3.setText("Target Animal:");
            txtExtra3.setEnabled(true);
        } else if (category.equals("Litter")) {
            lblExtra1.setText("Weight (kg):");
            lblExtra2.setText("Material Type:");
            lblExtra3.setText("-");
            txtExtra3.setEnabled(false);
        } else {
            lblExtra1.setText("Material:");
            lblExtra2.setText("Recommended Animal:");
            lblExtra3.setText("-");
            txtExtra3.setEnabled(false);
        }
    }

    /**
     * Adds the supply.
     */
    private void addSupply() {
        lblMsg.setText(null);
        if (txtName.getText().isEmpty() || txtPrice.getText().isEmpty() || txtStock.getText().isEmpty() || txtExtra1.getText().isEmpty() || txtExtra2.getText().isEmpty()
                || (txtExtra3.isEnabled() && txtExtra3.getText().isEmpty())) {
            lblMsg.setText("Please fill all of the fields");
            return;
        }
        try {
            String name = txtName.getText();
            double price = Double.parseDouble(txtPrice.getText());
            int stock = Integer.parseInt(txtStock.getText());

            Supply supply;
            String category = categoryCMB.getSelectedItem().toString();
            if (category.equals("Food")) {
                LocalDate.parse(txtExtra2.getText());
                supply = new Food(name, price, stock, Double.parseDouble(txtExtra1.getText()), txtExtra2.getText(), txtExtra3.getText());
            } else if (category.equals("Litter")) {
                supply = new Litter(name, price, stock, Double.parseDouble(txtExtra1.getText()), txtExtra2.getText());
            } else {
                supply = new Toy(name, price, stock, txtExtra1.getText(), txtExtra2.getText());
            }

            system.addSupply(supply);
            outputTA.setText("Added:\n" + supply);
            clear();
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter valid numbers.");
        } catch (DateTimeParseException ex) {
            lblMsg.setText("Date must be yyyy-MM-dd.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    /**
     * Delete supply.
     */
    private void deleteSupply() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText());
            if (system.removeSupply(id)) {
                outputTA.setText("Supply " + id + " deleted.");
            } else {
                lblMsg.setText("Supply not found.");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        }
    }

    /**
     * Search supply.
     */
    private void searchSupply() {
        lblMsg.setText(null);
        try {
            Supply s = system.searchSupply(Integer.parseInt(txtId.getText()));
            if (s == null) {
                lblMsg.setText("Supply not found.");
            } else {
                outputTA.setText(s + "\nInventory Value= " + s.getInventoryValue() + " TL");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        }
    }

    /**
     * Restock.
     */
    private void restock() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText());
            int amount = Integer.parseInt(txtAmount.getText());
            system.restockSupply(id, amount);
            outputTA.setText("Restocked:\n" + system.searchSupply(id));
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter valid numbers.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    /**
     * Low stock.
     */
    private void lowStock() {
        lblMsg.setText(null);
        try {
            int limit = Integer.parseInt(txtAmount.getText());
            outputTA.setText(system.listToText(system.getLowStockSupplies(limit)));
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid amount.");
        }
    }

    /**
     * Sort by price.
     */
    private void sortByPrice() {
        lblMsg.setText(null);
        outputTA.setText(system.listToText(system.getSortedSupplies(new SupplyPriceComparator())));
    }

    /**
     * Clear.
     */
    private void clear() {
        txtName.setText(null);
        txtPrice.setText(null);
        txtStock.setText(null);
        txtExtra1.setText(null);
        txtExtra2.setText(null);
        txtExtra3.setText(null);
    }
}
