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
import javax.swing.border.EmptyBorder;

import petshop.event.PetShopEvent;
import petshop.interfaces.PetShopListener;
import petshop.system.PetShopSystem;

/** Records adoptions for available pets and displays the adoption history. */
public class AdoptionFrame extends JFrame {

    private PetShopSystem system;

    private JPanel contentPane;

    private JComboBox<String> customersCMB;

    private JComboBox<String> petsCMB;

    private JLabel lblMsg;

    private JTextArea outputTA;

    public AdoptionFrame(PetShopSystem system, MainFrame mainFrame) {
        this.system = system;
        setTitle("Adoptions");
        setBounds(100, 100, 850, 550);
        setResizable(false);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Adoptions");
        lblTitle.setBounds(20, 10, 480, 22);
        contentPane.add(lblTitle);
        lblTitle.setFont(lblTitle.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JButton btnBack = new JButton("Back to Menu");
        btnBack.setBounds(675, 10, 135, 28);
        btnBack.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainFrame.showMain(AdoptionFrame.this);
            }
        });
        contentPane.add(btnBack);
        JLabel lblTransaction = new JLabel("New adoption");
        lblTransaction.setBounds(20, 45, 360, 22);
        contentPane.add(lblTransaction);
        lblTransaction.setFont(lblTransaction.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JLabel lblCustomers = new JLabel("Customer (ID - name):");
        lblCustomers.setBounds(20, 76, 220, 22);
        contentPane.add(lblCustomers);
        customersCMB = new JComboBox<String>();
        customersCMB.setBounds(240, 76, 545, 24);
        contentPane.add(customersCMB);
        JLabel lblPets = new JLabel("Pet (ID - name / fee):");
        lblPets.setBounds(20, 112, 220, 22);
        contentPane.add(lblPets);
        petsCMB = new JComboBox<String>();
        petsCMB.setBounds(240, 112, 545, 24);
        contentPane.add(petsCMB);
        JButton btnAction = new JButton("Complete Adoption");
        btnAction.setBounds(20, 188, 180, 28);
        btnAction.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adopt();
            }
        });
        contentPane.add(btnAction);
        JButton btnDisplay = new JButton("Display Adoptions");
        btnDisplay.setBounds(210, 188, 180, 28);
        btnDisplay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText("");
                outputTA.setText(system.displayAdoptions());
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
        petsCMB.setModel(new DefaultComboBoxModel<String>(system.getAvailablePetNames()));
        petsCMB.setSelectedIndex(-1);
    }

    private void adopt() {
        lblMsg.setText(null);
        if (customersCMB.getSelectedItem() == null) {
            lblMsg.setText(customersCMB.getItemCount() == 0 ? "Register a customer first." : "Select a customer.");
            return;
        }
        if (petsCMB.getSelectedItem() == null) {
            lblMsg.setText(petsCMB.getItemCount() == 0 ? "There is no pet available to adopt." : "Select a pet.");
            return;
        }
        try {
            int customerId = Integer.parseInt(customersCMB.getSelectedItem().toString().split("-")[0]);
            String selected = petsCMB.getSelectedItem().toString();
            int petId = Integer.parseInt(selected.split("-")[0]);

            system.adoptPet(customerId, petId);
            outputTA.setText("");
            lblMsg.setText("Adoption completed successfully.");
            outputTA.setCaretPosition(0);
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid customer ID.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

}
