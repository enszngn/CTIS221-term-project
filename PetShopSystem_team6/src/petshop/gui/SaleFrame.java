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
import petshop.exception.InvalidInputException;
import petshop.interfaces.PetShopListener;
import petshop.model.Sale;
import petshop.system.PetShopSystem;

// Frame for selling supplies.
public class SaleFrame extends JFrame {

    private PetShopSystem system;

    private JPanel contentPane;
    private JTextField txtCustomerId;
    private JComboBox<String> suppliesCMB;
    private JTextField txtQuantity;
    private JLabel lblMsg;
    private JTextArea outputTA;

    // Creates the frame: the labels, the fields, the buttons and the text area.
    // It also registers a listener, so the combo box is filled again after every event.
    public SaleFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Sales");
        setBounds(100, 100, 596, 399);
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

        JLabel lblSupplies = new JLabel();
        lblSupplies.setText("Supply:");
        lblSupplies.setBounds(10, 43, 200, 14);
        contentPane.add(lblSupplies);

        suppliesCMB = new JComboBox<String>();
        suppliesCMB.setBounds(210, 40, 170, 22);
        contentPane.add(suppliesCMB);

        JLabel lblQuantity = new JLabel();
        lblQuantity.setText("Quantity:");
        lblQuantity.setBounds(10, 72, 200, 14);
        contentPane.add(lblQuantity);

        txtQuantity = new JTextField();
        txtQuantity.setBounds(210, 69, 170, 22);
        contentPane.add(txtQuantity);

        JButton btnSell = new JButton();
        btnSell.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                sell();
            }
        });
        btnSell.setText("Sell");
        btnSell.setBounds(10, 106, 150, 23);
        contentPane.add(btnSell);

        JButton btnDisplay = new JButton();
        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText(null);
                outputTA.setText(system.displaySales());
            }
        });
        btnDisplay.setText("Display Sales");
        btnDisplay.setBounds(168, 106, 150, 23);
        contentPane.add(btnDisplay);

        lblMsg = new JLabel("");
        lblMsg.setBounds(10, 137, 560, 14);
        contentPane.add(lblMsg);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 159, 560, 190);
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

    // Fills the supply combo box with "ID-Name" items for every supply.
    // Note: it runs after every event, even events not about supplies.
    // The selected item goes back to the first one.
    private void fillComboBox() {
        suppliesCMB.setModel(new DefaultComboBoxModel<String>(system.getSupplyNames()));
    }

    // Sells the selected supply to the customer in the Customer ID field.
    // The supply ID is taken from the part before "-" in the combo box item.
    // Error: shows a message if the ID or quantity is not a number, there is no supply
    // in the combo box, the system rejects the sale (unknown customer, quantity 0 or
    // negative, expired food), or there is not enough stock.
    // Note: supply names that contain "-" still work, because only the first part is used.
    private void sell() {
        lblMsg.setText(null);
        if (txtCustomerId.getText().isEmpty() || txtQuantity.getText().isEmpty()) {
            lblMsg.setText("Please fill all of the fields");
            return;
        }
        if (suppliesCMB.getSelectedItem() == null) {
            lblMsg.setText("There is no supply to sell.");
            return;
        }
        try {
            int customerId = Integer.parseInt(txtCustomerId.getText());
            String selected = suppliesCMB.getSelectedItem().toString();
            int supplyId = Integer.parseInt(selected.split("-")[0]); // "3-Cat Food" -> 3
            int quantity = Integer.parseInt(txtQuantity.getText());

            Sale sale = system.sellSupply(customerId, supplyId, quantity);
            outputTA.setText("Sold: " + sale);
            clear();
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter valid numbers.");
        } catch (InvalidInputException ex) {
            lblMsg.setText(ex.getMessage());
        } catch (InsufficientStockException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    // Clears the text fields.
    private void clear() {
        txtCustomerId.setText(null);
        txtQuantity.setText(null);
    }
}
