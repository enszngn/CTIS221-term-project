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

import petshop.model.Food;
import petshop.model.Litter;
import petshop.model.Supply;
import petshop.model.Toy;
import petshop.system.PetShopSystem;

/** Provides supply registration, search, deletion, display and restocking. */
public class SupplyFrame extends JFrame {

    private PetShopSystem system;

    private JPanel contentPane;

    private JComboBox<String> categoryCMB;

    private JTextField txtNewId;

    private JTextField txtName;

    private JTextField txtPrice;

    private JTextField txtStock;

    private JLabel lblExtra1;

    private JLabel lblExtra2;

    private JLabel lblExtra3;

    private JTextField txtExtra1;

    private JTextField txtExtra2;

    private JTextField txtExtra3;

    private JTextField txtId;

    private JTextField txtAmount;

    private JLabel lblMsg;

    private JTextArea outputTA;

    public SupplyFrame(PetShopSystem system, MainFrame mainFrame) {
        this.system = system;
        setTitle("Supplies");
        setBounds(100, 100, 955, 670);
        setResizable(false);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Supplies");
        lblTitle.setBounds(20, 10, 480, 22);
        contentPane.add(lblTitle);
        lblTitle.setFont(lblTitle.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JButton btnBack = new JButton("Back to Menu");
        btnBack.setBounds(780, 10, 135, 28);
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showMain(SupplyFrame.this);
            }
        });
        contentPane.add(btnBack);
        JLabel lblAddSection = new JLabel("Add a new supply");
        lblAddSection.setBounds(20, 45, 360, 22);
        contentPane.add(lblAddSection);
        lblAddSection.setFont(lblAddSection.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JLabel lblNewId = new JLabel("Supply ID:");
        lblNewId.setBounds(20, 76, 220, 22);
        contentPane.add(lblNewId);
        txtNewId = new JTextField();
        txtNewId.setBounds(240, 76, 180, 24);
        contentPane.add(txtNewId);
        JLabel lblCategory = new JLabel("Category:");
        lblCategory.setBounds(20, 108, 220, 22);
        contentPane.add(lblCategory);
        categoryCMB = new JComboBox<String>(new String[] {"Food", "Litter", "Toy"});
        categoryCMB.setBounds(240, 108, 180, 24);
        contentPane.add(categoryCMB);
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(20, 140, 220, 22);
        contentPane.add(lblName);
        txtName = new JTextField();
        txtName.setBounds(240, 140, 180, 24);
        contentPane.add(txtName);
        JLabel lblPrice = new JLabel("Unit price (TL):");
        lblPrice.setBounds(20, 172, 220, 22);
        contentPane.add(lblPrice);
        txtPrice = new JTextField();
        txtPrice.setBounds(240, 172, 180, 24);
        contentPane.add(txtPrice);
        JLabel lblStock = new JLabel("Initial stock:");
        lblStock.setBounds(20, 204, 220, 22);
        contentPane.add(lblStock);
        txtStock = new JTextField();
        txtStock.setBounds(240, 204, 180, 24);
        contentPane.add(txtStock);
        lblExtra1 = new JLabel();
        lblExtra1.setBounds(20, 236, 220, 22);
        contentPane.add(lblExtra1);
        txtExtra1 = new JTextField();
        txtExtra1.setBounds(240, 236, 180, 24);
        contentPane.add(txtExtra1);
        lblExtra2 = new JLabel();
        lblExtra2.setBounds(20, 268, 220, 22);
        contentPane.add(lblExtra2);
        txtExtra2 = new JTextField();
        txtExtra2.setBounds(240, 268, 180, 24);
        contentPane.add(txtExtra2);
        lblExtra3 = new JLabel();
        lblExtra3.setBounds(20, 300, 220, 22);
        contentPane.add(lblExtra3);
        txtExtra3 = new JTextField();
        txtExtra3.setBounds(240, 300, 180, 24);
        contentPane.add(txtExtra3);
        JButton btnAdd = new JButton("Add Supply");
        btnAdd.setBounds(240, 342, 180, 28);
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addSupply();
            }
        });
        contentPane.add(btnAdd);
        JLabel lblManageSection = new JLabel("Find, delete or restock");
        lblManageSection.setBounds(475, 45, 360, 22);
        contentPane.add(lblManageSection);
        lblManageSection.setFont(lblManageSection.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JLabel lblId = new JLabel("Supply ID:");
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
                searchSupply();
            }
        });
        contentPane.add(btnSearch);
        JButton btnDelete = new JButton("Delete ID");
        btnDelete.setBounds(605, 108, 125, 28);
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteSupply();
            }
        });
        contentPane.add(btnDelete);
        JLabel lblAmount = new JLabel("Quantity to add:");
        lblAmount.setBounds(475, 146, 220, 22);
        contentPane.add(lblAmount);
        txtAmount = new JTextField();
        txtAmount.setBounds(695, 146, 180, 24);
        contentPane.add(txtAmount);
        JButton btnRestock = new JButton("Restock ID");
        btnRestock.setBounds(695, 178, 180, 28);
        btnRestock.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                restock();
            }
        });
        contentPane.add(btnRestock);
        JButton btnDisplay = new JButton("Display All");
        btnDisplay.setBounds(20, 382, 130, 28);
        btnDisplay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText("");
                outputTA.setText(system.displaySupplies());
                outputTA.setCaretPosition(0);
            }
        });
        contentPane.add(btnDisplay);
        lblMsg = new JLabel("");
        lblMsg.setBounds(20, 412, 910, 24);
        contentPane.add(lblMsg);
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 442, 910, 168);
        contentPane.add(scrollPane);

        outputTA = new JTextArea();
        outputTA.setEditable(false);
        outputTA.setLineWrap(true);
        outputTA.setWrapStyleWord(true);
        outputTA.setMargin(new java.awt.Insets(8, 8, 8, 8));
        scrollPane.setViewportView(outputTA);
        categoryCMB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                changeLabels();
                txtExtra1.setText("");
                txtExtra2.setText("");
                txtExtra3.setText("");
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
        String category = categoryCMB.getSelectedItem().toString();
        if (category.equals("Food")) {
            lblExtra1.setText("Weight (kg):");
            lblExtra2.setText("Expiry date (yyyy-MM-dd):");
            lblExtra3.setVisible(true);
            txtExtra3.setVisible(true);
            lblExtra3.setText("Target Animal:");
            txtExtra3.setEnabled(true);
        } else if (category.equals("Litter")) {
            lblExtra1.setText("Weight (kg):");
            lblExtra2.setText("Material Type:");
            lblExtra3.setVisible(false);
            txtExtra3.setVisible(false);
            txtExtra3.setEnabled(false);
        } else {
            lblExtra1.setText("Material:");
            lblExtra2.setText("Recommended Animal:");
            lblExtra3.setVisible(false);
            txtExtra3.setVisible(false);
            txtExtra3.setEnabled(false);
        }
    }

    private void addSupply() {
        lblMsg.setText(null);
        if (txtNewId.getText().trim().isEmpty() || txtName.getText().trim().isEmpty() || txtPrice.getText().trim().isEmpty() || txtStock.getText().trim().isEmpty() || txtExtra1.getText().trim().isEmpty() || txtExtra2.getText().trim().isEmpty()
                || (txtExtra3.isEnabled() && txtExtra3.getText().trim().isEmpty())) {
            lblMsg.setText("Complete the fields for this operation.");
            return;
        }
        try {
            int id = Integer.parseInt(txtNewId.getText().trim());
            String name = txtName.getText().trim();
            double price = Double.parseDouble(txtPrice.getText().trim());
            int stock = Integer.parseInt(txtStock.getText().trim());

            Supply supply;
            String category = categoryCMB.getSelectedItem().toString();
            if (category.equals("Food")) {
                LocalDate.parse(txtExtra2.getText().trim());
                supply = new Food(id, name, price, stock, Double.parseDouble(txtExtra1.getText().trim()), txtExtra2.getText().trim(), txtExtra3.getText().trim());
            } else if (category.equals("Litter")) {
                supply = new Litter(id, name, price, stock, Double.parseDouble(txtExtra1.getText().trim()), txtExtra2.getText().trim());
            } else {
                supply = new Toy(id, name, price, stock, txtExtra1.getText().trim(), txtExtra2.getText().trim());
            }

            if (system.addSupply(supply)) {
                outputTA.setText("");
                lblMsg.setText("Supply added successfully.");
                outputTA.setCaretPosition(0);
                clear();
            } else {
                lblMsg.setText("This supply ID already exists.");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter valid numbers.");
        } catch (DateTimeParseException ex) {
            lblMsg.setText("Date must be yyyy-MM-dd.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    private void deleteSupply() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            if (system.removeSupply(id)) {
                outputTA.setText("");
                lblMsg.setText("Supply " + id + " deleted.");
                outputTA.setCaretPosition(0);
            } else {
                lblMsg.setText("Supply not found.");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    private void searchSupply() {
        lblMsg.setText(null);
        try {
            Supply s = system.searchSupply(Integer.parseInt(txtId.getText().trim()));
            if (s == null) {
                lblMsg.setText("Supply not found.");
            } else {
                outputTA.setText(s.toString());
                outputTA.setCaretPosition(0);
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        }
    }

    private void restock() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            int amount = Integer.parseInt(txtAmount.getText().trim());
            system.restockSupply(id, amount);
            outputTA.setText("");
            lblMsg.setText("Supply restocked successfully.");
            outputTA.setCaretPosition(0);
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter valid numbers.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    private void clear() {
        txtNewId.setText(null);
        txtName.setText(null);
        txtPrice.setText(null);
        txtStock.setText(null);
        txtExtra1.setText(null);
        txtExtra2.setText(null);
        txtExtra3.setText(null);
    }
}
