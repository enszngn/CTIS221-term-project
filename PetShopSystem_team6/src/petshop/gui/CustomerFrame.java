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
import javax.swing.text.DefaultCaret;

import petshop.model.Customer;
import petshop.system.PetShopSystem;

// TODO: Auto-generated Javadoc
/**
 * The Class CustomerFrame.
 */
public class CustomerFrame extends JFrame {

    /** The system. */
    private PetShopSystem system;

    /** The content pane. */
    private JPanel contentPane;
    
    /** The txt first name. */
    private JTextField txtFirstName;
    
    /** The txt last name. */
    private JTextField txtLastName;
    
    /** The txt phone. */
    private JTextField txtPhone;
    
    /** The txt email. */
    private JTextField txtEmail;
    
    /** The txt id. */
    private JTextField txtId;
    
    /** The lbl msg. */
    private JLabel lblMsg;
    
    /** The output TA. */
    private JTextArea outputTA;

    /**
     * Instantiates a new customer frame.
     *
     * @param system the system
     */
    public CustomerFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Customers");
        setBounds(100, 100, 596, 457);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblFirstName = new JLabel();
        lblFirstName.setText("First Name:");
        lblFirstName.setBounds(10, 14, 200, 14);
        contentPane.add(lblFirstName);

        txtFirstName = new JTextField();
        txtFirstName.setBounds(210, 11, 170, 22);
        contentPane.add(txtFirstName);

        JLabel lblLastName = new JLabel();
        lblLastName.setText("Last Name:");
        lblLastName.setBounds(10, 43, 200, 14);
        contentPane.add(lblLastName);

        txtLastName = new JTextField();
        txtLastName.setBounds(210, 40, 170, 22);
        contentPane.add(txtLastName);

        JLabel lblPhone = new JLabel();
        lblPhone.setText("Phone:");
        lblPhone.setBounds(10, 72, 200, 14);
        contentPane.add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(210, 69, 170, 22);
        contentPane.add(txtPhone);

        JLabel lblEmail = new JLabel();
        lblEmail.setText("E-mail:");
        lblEmail.setBounds(10, 101, 200, 14);
        contentPane.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(210, 98, 170, 22);
        contentPane.add(txtEmail);

        JLabel lblId = new JLabel();
        lblId.setText("Customer ID (delete / search):");
        lblId.setBounds(10, 130, 200, 14);
        contentPane.add(lblId);

        txtId = new JTextField();
        txtId.setBounds(210, 127, 170, 22);
        contentPane.add(txtId);

        JButton btnAdd = new JButton();
        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCustomer();
            }
        });
        btnAdd.setText("Add");
        btnAdd.setBounds(10, 164, 95, 23);
        contentPane.add(btnAdd);

        JButton btnDelete = new JButton();
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteCustomer();
            }
        });
        btnDelete.setText("Delete");
        btnDelete.setBounds(113, 164, 95, 23);
        contentPane.add(btnDelete);

        JButton btnSearch = new JButton();
        btnSearch.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchCustomer();
            }
        });
        btnSearch.setText("Search");
        btnSearch.setBounds(216, 164, 95, 23);
        contentPane.add(btnSearch);

        JButton btnDisplay = new JButton();
        btnDisplay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText(null);
                outputTA.setText(system.displayCustomers());
            }
        });
        btnDisplay.setText("Display");
        btnDisplay.setBounds(319, 164, 95, 23);
        contentPane.add(btnDisplay);

        lblMsg = new JLabel("");
        lblMsg.setBounds(10, 195, 560, 14);
        contentPane.add(lblMsg);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 217, 560, 190);
        contentPane.add(scrollPane);

        outputTA = new JTextArea();
        outputTA.setEditable(false);
        // keeps the view at the top when a long text is shown
        ((DefaultCaret) outputTA.getCaret()).setUpdatePolicy(DefaultCaret.NEVER_UPDATE);
        scrollPane.setViewportView(outputTA);
    }

    /**
     * Adds the customer.
     */
    private void addCustomer() {
        lblMsg.setText(null);
        if (txtFirstName.getText().isEmpty() || txtLastName.getText().isEmpty() || txtPhone.getText().isEmpty() || txtEmail.getText().isEmpty()) {
            lblMsg.setText("Please fill all of the fields");
            return;
        }
        try {
            Customer c = new Customer(txtFirstName.getText(), txtLastName.getText(), txtPhone.getText(), txtEmail.getText());
            if (system.addCustomer(c)) {
                outputTA.setText("Added:\n" + c);
                clear();
            } else {
                lblMsg.setText("This e-mail is already registered.");
            }
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    /**
     * Delete customer.
     */
    private void deleteCustomer() {
        lblMsg.setText(null);
        try {
            int id = Integer.parseInt(txtId.getText());
            if (system.removeCustomer(id)) {
                outputTA.setText("Customer " + id + " deleted.");
            } else {
                lblMsg.setText("Customer not found.");
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        }
    }

    /**
     * Search customer.
     */
    private void searchCustomer() {
        lblMsg.setText(null);
        try {
            Customer c = system.searchCustomer(Integer.parseInt(txtId.getText()));
            if (c == null) {
                lblMsg.setText("Customer not found.");
            } else {
                outputTA.setText(c.toString());
            }
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid ID.");
        }
    }

    /**
     * Clear.
     */
    private void clear() {
        txtFirstName.setText(null);
        txtLastName.setText(null);
        txtPhone.setText(null);
        txtEmail.setText(null);
    }
}
