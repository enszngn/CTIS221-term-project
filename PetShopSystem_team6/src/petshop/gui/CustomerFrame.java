package petshop.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import petshop.model.Customer;
import petshop.system.PetShopSystem;

/** Provides customer registration, search, deletion and display. */
public class CustomerFrame extends JFrame {

    private PetShopSystem system;
    private JPanel contentPane;
    private JTextField txtFirstName;
    private JTextField txtLastName;
    private JTextField txtPhone;
    private JTextField txtNewId;
    private JTextField txtId;
    private JLabel lblMsg;
    private JTextArea outputTA;
    
    MainFrame mF;

    public CustomerFrame(PetShopSystem system, MainFrame mainFrame) {
    	mF = mainFrame;
        this.system = system;
        setTitle("Customers");
        setBounds(100, 100, 850, 550);
        setResizable(false);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Customers");
        lblTitle.setBounds(20, 10, 480, 22);
        contentPane.add(lblTitle);
        lblTitle.setFont(lblTitle.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JButton btnBack = new JButton("Back to Menu");
        btnBack.setBounds(675, 10, 135, 28);
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	mF.setVisible(true);
                setVisible(false);
            }
        });
        contentPane.add(btnBack);
        JLabel lblAddSection = new JLabel("Register a customer");
        lblAddSection.setBounds(20, 45, 360, 22);
        contentPane.add(lblAddSection);
        lblAddSection.setFont(lblAddSection.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JLabel lblFirstName = new JLabel("First name:");
        lblFirstName.setBounds(20, 108, 145, 22);
        contentPane.add(lblFirstName);
        txtFirstName = new JTextField();
        txtFirstName.setBounds(165, 108, 200, 24);
        contentPane.add(txtFirstName);
        JLabel lblLastName = new JLabel("Last name:");
        lblLastName.setBounds(20, 140, 145, 22);
        contentPane.add(lblLastName);
        txtLastName = new JTextField();
        txtLastName.setBounds(165, 140, 200, 24);
        contentPane.add(txtLastName);
        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(20, 172, 145, 22);
        contentPane.add(lblPhone);
        txtPhone = new JTextField();
        txtPhone.setBounds(165, 172, 200, 24);
        contentPane.add(txtPhone);
        JLabel lblNewId = new JLabel("Customer ID:");
        lblNewId.setBounds(20, 76, 145, 22);
        contentPane.add(lblNewId);
        txtNewId = new JTextField();
        txtNewId.setBounds(165, 76, 200, 24);
        contentPane.add(txtNewId);
        JButton btnAdd = new JButton("Add Customer");
        btnAdd.setBounds(165, 210, 200, 28);
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCustomer();
            }
        });
        contentPane.add(btnAdd);
        JLabel lblManageSection = new JLabel("Find or delete a customer");
        lblManageSection.setBounds(425, 45, 360, 22);
        contentPane.add(lblManageSection);
        lblManageSection.setFont(lblManageSection.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JLabel lblId = new JLabel("Customer ID:");
        lblId.setBounds(425, 76, 155, 22);
        contentPane.add(lblId);
        txtId = new JTextField();
        txtId.setBounds(580, 76, 200, 24);
        contentPane.add(txtId);
        JButton btnSearch = new JButton("Search ID");
        btnSearch.setBounds(425, 112, 145, 28);
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchCustomer();
            }
        });
        contentPane.add(btnSearch);
        JButton btnDelete = new JButton("Delete ID");
        btnDelete.setBounds(580, 112, 200, 28);
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteCustomer();
            }
        });
        contentPane.add(btnDelete);
        JButton btnDisplay = new JButton("Display All Customers");
        btnDisplay.setBounds(425, 176, 355, 28);
        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText("");
                outputTA.setText(system.displayCustomers());
                outputTA.setCaretPosition(0);
            }
        });
        contentPane.add(btnDisplay);
        lblMsg = new JLabel("");
        lblMsg.setBounds(20, 255, 805, 24);
        contentPane.add(lblMsg);
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 285, 805, 205);
        contentPane.add(scrollPane);

        outputTA = new JTextArea();
        outputTA.setEditable(false);
        outputTA.setLineWrap(true);
        outputTA.setWrapStyleWord(true);
        outputTA.setMargin(new java.awt.Insets(8, 8, 8, 8));
        scrollPane.setViewportView(outputTA);
        refresh();
    }

    public void refresh() {
        lblMsg.setText("");
        outputTA.setText("");
        outputTA.setCaretPosition(0);
    }

    private void addCustomer() {
        lblMsg.setText(null);
        if (txtFirstName.getText().trim().isEmpty() || txtLastName.getText().trim().isEmpty() || txtPhone.getText().trim().isEmpty() || txtNewId.getText().trim().isEmpty()) {
            lblMsg.setText("Complete the fields for this operation.");
            return;
        }
        try {
            Customer c = new Customer(Integer.parseInt(txtNewId.getText().trim()), txtFirstName.getText().trim(), txtLastName.getText().trim(), txtPhone.getText().trim());
            if (system.addCustomer(c)) {
                outputTA.setText("");
                lblMsg.setText("Customer added successfully.");
                outputTA.setCaretPosition(0);
                clear();
            } else {
                lblMsg.setText("This customer ID already exists.");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid customer ID.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    private void deleteCustomer() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            if (system.removeCustomer(id)) {
                outputTA.setText("");
                lblMsg.setText("Customer " + id + " deleted.");
                outputTA.setCaretPosition(0);
            } else {
                lblMsg.setText("Customer not found.");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    private void searchCustomer() {
        lblMsg.setText(null);
        try {
            Customer c = system.searchCustomer(Integer.parseInt(txtId.getText().trim()));
            if (c == null) {
                lblMsg.setText("Customer not found.");
            } else {
                outputTA.setText(c.toString());
                outputTA.setCaretPosition(0);
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        }
    }

    private void clear() {
        txtFirstName.setText(null);
        txtLastName.setText(null);
        txtPhone.setText(null);
        txtNewId.setText(null);
    }
}
