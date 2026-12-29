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
import petshop.exception.InsufficientStockException;
import petshop.interfaces.PetShopListener;
import petshop.system.PetShopSystem;

/** Records sales using the System class and displays the sale history. */
public class SaleFrame extends JFrame {

    private PetShopSystem system;

    private JPanel contentPane;

    private JComboBox<String> customersCMB;

    private JComboBox<String> suppliesCMB;

    private JTextField txtQuantity;

    private JLabel lblMsg;

    private JTextArea outputTA;

    public SaleFrame(PetShopSystem system, MainFrame mainFrame) {
        this.system = system;
        setTitle("Sales");
        setBounds(100, 100, 850, 550);
        setResizable(false);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Sales");
        lblTitle.setBounds(20, 10, 480, 22);
        contentPane.add(lblTitle);
        lblTitle.setFont(lblTitle.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JButton btnBack = new JButton("Back to Menu");
        btnBack.setBounds(675, 10, 135, 28);
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showMain(SaleFrame.this);
            }
        });
        contentPane.add(btnBack);
        JLabel lblTransaction = new JLabel("New sale");
        lblTransaction.setBounds(20, 45, 360, 22);
        contentPane.add(lblTransaction);
        lblTransaction.setFont(lblTransaction.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JLabel lblCustomers = new JLabel("Customer (ID - name):");
        lblCustomers.setBounds(20, 76, 220, 22);
        contentPane.add(lblCustomers);
        customersCMB = new JComboBox<String>();
        customersCMB.setBounds(240, 76, 545, 24);
        contentPane.add(customersCMB);
        JLabel lblSupplies = new JLabel("Supply (ID - name / price):");
        lblSupplies.setBounds(20, 112, 220, 22);
        contentPane.add(lblSupplies);
        suppliesCMB = new JComboBox<String>();
        suppliesCMB.setBounds(240, 112, 545, 24);
        contentPane.add(suppliesCMB);
        JLabel lblQuantity = new JLabel("Quantity:");
        lblQuantity.setBounds(20, 148, 220, 22);
        contentPane.add(lblQuantity);
        txtQuantity = new JTextField();
        txtQuantity.setBounds(240, 148, 120, 24);
        contentPane.add(txtQuantity);
        JButton btnAction = new JButton("Complete Sale");
        btnAction.setBounds(20, 188, 180, 28);
        btnAction.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sell();
            }
        });
        contentPane.add(btnAction);
        JButton btnDisplay = new JButton("Display Sales");
        btnDisplay.setBounds(210, 188, 180, 28);
        btnDisplay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText("");
                outputTA.setText(system.displaySales());
                outputTA.setCaretPosition(0);
            }
        });
        contentPane.add(btnDisplay);
        lblMsg = new JLabel("");
        lblMsg.setBounds(20, 240, 805, 24);
        contentPane.add(lblMsg);
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 270, 805, 220);
        contentPane.add(scrollPane);

        outputTA = new JTextArea();
        outputTA.setEditable(false);
        outputTA.setLineWrap(true);
        outputTA.setWrapStyleWord(true);
        outputTA.setMargin(new java.awt.Insets(8, 8, 8, 8));
        scrollPane.setViewportView(outputTA);
        system.addListener(new PetShopListener() {
            @Override
            public void onPetShopEvent(PetShopEvent e) {
                fillComboBox();
            }
        });
        refresh();
    }

    public void refresh() {
        lblMsg.setText("");
        fillComboBox();
        outputTA.setText("");
        outputTA.setCaretPosition(0);
    }

    private void fillComboBox() {
        customersCMB.setModel(new DefaultComboBoxModel<String>(system.getCustomerNames()));
        customersCMB.setSelectedIndex(-1);
        suppliesCMB.setModel(new DefaultComboBoxModel<String>(system.getSupplyNames()));
        suppliesCMB.setSelectedIndex(-1);
    }

    private void sell() {
        lblMsg.setText(null);
        if (customersCMB.getSelectedItem() == null) {
            lblMsg.setText(customersCMB.getItemCount() == 0 ? "Register a customer first." : "Select a customer.");
            return;
        }
        if (suppliesCMB.getSelectedItem() == null) {
            lblMsg.setText(suppliesCMB.getItemCount() == 0 ? "There is no supply available to sell." : "Select a supply.");
            return;
        }
        if (txtQuantity.getText().trim().isEmpty()) {
            lblMsg.setText("Enter the quantity to sell.");
            return;
        }
        try {
            int customerId = Integer.parseInt(customersCMB.getSelectedItem().toString().split("-")[0]);
            String selected = suppliesCMB.getSelectedItem().toString();
            int supplyId = Integer.parseInt(selected.split("-")[0]);
            int quantity = Integer.parseInt(txtQuantity.getText().trim());

            system.sellSupply(customerId, supplyId, quantity);
            outputTA.setText("");
            lblMsg.setText("Sale completed successfully.");
            outputTA.setCaretPosition(0);
            clear();
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter valid numbers.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        } catch (InsufficientStockException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    private void clear() {
        txtQuantity.setText(null);
    }
}
