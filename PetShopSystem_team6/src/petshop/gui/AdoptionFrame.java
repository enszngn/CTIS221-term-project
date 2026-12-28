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
import javax.swing.text.DefaultCaret;

import petshop.event.PetShopEvent;
import petshop.exception.PetAlreadyAdoptedException;
import petshop.interfaces.PetShopListener;
import petshop.model.Adoption;
import petshop.system.PetShopSystem;

// TODO: Auto-generated Javadoc
/**
 * The Class AdoptionFrame.
 */
public class AdoptionFrame extends JFrame {

    /** The system. */
    private PetShopSystem system;

    /** The content pane. */
    private JPanel contentPane;
    
    /** The txt customer id. */
    private JTextField txtCustomerId;
    
    /** The pets CMB. */
    private JComboBox<String> petsCMB;
    
    /** The lbl msg. */
    private JLabel lblMsg;
    
    /** The output TA. */
    private JTextArea outputTA;

    /**
     * Instantiates a new adoption frame.
     *
     * @param system the system
     */
    public AdoptionFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Adoptions");
        setBounds(100, 100, 596, 370);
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

        JLabel lblPets = new JLabel();
        lblPets.setText("Pet:");
        lblPets.setBounds(10, 43, 200, 14);
        contentPane.add(lblPets);

        petsCMB = new JComboBox<String>();
        petsCMB.setBounds(210, 40, 170, 22);
        contentPane.add(petsCMB);

        JButton btnAdopt = new JButton();
        btnAdopt.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adopt();
            }
        });
        btnAdopt.setText("Adopt");
        btnAdopt.setBounds(10, 77, 150, 23);
        contentPane.add(btnAdopt);

        JButton btnDisplay = new JButton();
        btnDisplay.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                lblMsg.setText(null);
                outputTA.setText(system.displayAdoptions());
            }
        });
        btnDisplay.setText("Display Adoptions");
        btnDisplay.setBounds(168, 77, 150, 23);
        contentPane.add(btnDisplay);

        lblMsg = new JLabel("");
        lblMsg.setBounds(10, 108, 560, 14);
        contentPane.add(lblMsg);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 130, 560, 190);
        contentPane.add(scrollPane);

        outputTA = new JTextArea();
        outputTA.setEditable(false);
        // keeps the view at the top when a long text is shown
        ((DefaultCaret) outputTA.getCaret()).setUpdatePolicy(DefaultCaret.NEVER_UPDATE);
        scrollPane.setViewportView(outputTA);

        system.addListener(new PetShopListener() {
            @Override
            public void onPetShopEvent(PetShopEvent e) {
                fillComboBox();
            }
        });
        fillComboBox();
    }

    /**
     * Fill combo box.
     */
    private void fillComboBox() {
        petsCMB.setModel(new DefaultComboBoxModel<String>(system.getAvailablePetNames()));
    }

    /**
     * Adopt.
     */
    private void adopt() {
        lblMsg.setText(null);
        if (txtCustomerId.getText().isEmpty()) {
            lblMsg.setText("Please fill all of the fields");
            return;
        }
        if (petsCMB.getSelectedItem() == null) {
            lblMsg.setText("There is no pet to adopt.");
            return;
        }
        try {
            int customerId = Integer.parseInt(txtCustomerId.getText());
            String selected = petsCMB.getSelectedItem().toString();
            int petId = Integer.parseInt(selected.split("-")[0]);

            Adoption a = system.adoptPet(customerId, petId);
            outputTA.setText("Adopted:\n" + a);
            clear();
        } catch (NumberFormatException ex) {
            lblMsg.setText("Please enter a valid customer ID.");
        } catch (IllegalArgumentException ex) {
            lblMsg.setText(ex.getMessage());
        } catch (PetAlreadyAdoptedException ex) {
            lblMsg.setText(ex.getMessage());
        }
    }

    /**
     * Clear.
     */
    private void clear() {
        txtCustomerId.setText(null);
    }
}
