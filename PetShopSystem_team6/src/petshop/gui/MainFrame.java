package petshop.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import petshop.event.PetShopEvent;
import petshop.interfaces.PetShopListener;
import petshop.system.PetShopSystem;

// Main window. Opens the other frames and shows every event in the text area.
public class MainFrame extends JFrame implements PetShopListener {

    private JTextArea taLog = new JTextArea(20, 50);

    private PetFrame petFrame;
    private SupplyFrame supplyFrame;
    private CustomerFrame customerFrame;
    private SaleFrame saleFrame;
    private AdoptionFrame adoptionFrame;
    private ReportFrame reportFrame;

    // Builds the main window, creates all the other frames once and registers
    // itself as a listener of the system.
    // Note: each button shows the same frame again, so a frame is never opened twice.
    // Closing the main window closes the whole program.
    public MainFrame(PetShopSystem system) {
        system.addListener(this); // MainFrame is notified when data changes

        petFrame = new PetFrame(system);
        supplyFrame = new SupplyFrame(system);
        customerFrame = new CustomerFrame(system);
        saleFrame = new SaleFrame(system);
        adoptionFrame = new AdoptionFrame(system);
        reportFrame = new ReportFrame(system);

        setTitle("Pet Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JButton btnPets = new JButton("Pets");
        JButton btnSupplies = new JButton("Supplies");
        JButton btnCustomers = new JButton("Customers");
        JButton btnSales = new JButton("Sales");
        JButton btnAdoptions = new JButton("Adoptions");
        JButton btnReports = new JButton("Reports");

        btnPets.addActionListener(e -> petFrame.setVisible(true));
        btnSupplies.addActionListener(e -> supplyFrame.setVisible(true));
        btnCustomers.addActionListener(e -> customerFrame.setVisible(true));
        btnSales.addActionListener(e -> saleFrame.setVisible(true));
        btnAdoptions.addActionListener(e -> adoptionFrame.setVisible(true));
        btnReports.addActionListener(e -> reportFrame.setVisible(true));

        JPanel pnlButtons = new JPanel(new GridLayout(6, 1, 5, 5));
        pnlButtons.add(btnPets);
        pnlButtons.add(btnSupplies);
        pnlButtons.add(btnCustomers);
        pnlButtons.add(btnSales);
        pnlButtons.add(btnAdoptions);
        pnlButtons.add(btnReports);

        taLog.setEditable(false);
        add(pnlButtons, BorderLayout.WEST);
        add(new JScrollPane(taLog), BorderLayout.CENTER);
        pack();
    }

    // Called by the system after every change. Writes the event to the log area.
    @Override
    public void onPetShopEvent(PetShopEvent e) {
        taLog.append(e.getType() + ": " + e.getMessage() + "\n");
    }
}
