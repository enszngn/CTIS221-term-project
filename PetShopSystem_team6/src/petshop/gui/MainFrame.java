package petshop.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import petshop.event.PetShopEvent;
import petshop.interfaces.PetShopListener;
import petshop.system.PetShopSystem;

// TODO: Auto-generated Javadoc
/**
 * The Class MainFrame.
 */
public class MainFrame extends JFrame implements PetShopListener {

    /** The system. */
    private PetShopSystem system;

    /** The content pane. */
    private JPanel contentPane;
    
    /** The log TA. */
    private JTextArea logTA;

    /** The file name. */
    private final String fileName = "petshop.txt";

    /** The pet frame. */
    private PetFrame petFrame;
    
    /** The supply frame. */
    private SupplyFrame supplyFrame;
    
    /** The customer frame. */
    private CustomerFrame customerFrame;
    
    /** The sale frame. */
    private SaleFrame saleFrame;
    
    /** The adoption frame. */
    private AdoptionFrame adoptionFrame;
    
    /** The report frame. */
    private ReportFrame reportFrame;

    /**
     * Instantiates a new main frame.
     *
     * @param system the system
     */
    public MainFrame(PetShopSystem system) {
        this.system = system;
        system.addListener(this);

        petFrame = new PetFrame(system);
        supplyFrame = new SupplyFrame(system);
        customerFrame = new CustomerFrame(system);
        saleFrame = new SaleFrame(system);
        adoptionFrame = new AdoptionFrame(system);
        reportFrame = new ReportFrame(system);

        setTitle("Pet Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 700, 345);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JButton btnPets = new JButton();
        btnPets.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                petFrame.setVisible(true);
            }
        });
        btnPets.setText("Pets");
        btnPets.setBounds(10, 11, 112, 23);
        contentPane.add(btnPets);

        JButton btnSupplies = new JButton();
        btnSupplies.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                supplyFrame.setVisible(true);
            }
        });
        btnSupplies.setText("Supplies");
        btnSupplies.setBounds(10, 45, 112, 23);
        contentPane.add(btnSupplies);

        JButton btnCustomers = new JButton();
        btnCustomers.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                customerFrame.setVisible(true);
            }
        });
        btnCustomers.setText("Customers");
        btnCustomers.setBounds(10, 79, 112, 23);
        contentPane.add(btnCustomers);

        JButton btnSales = new JButton();
        btnSales.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saleFrame.setVisible(true);
            }
        });
        btnSales.setText("Sales");
        btnSales.setBounds(10, 113, 112, 23);
        contentPane.add(btnSales);

        JButton btnAdoptions = new JButton();
        btnAdoptions.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adoptionFrame.setVisible(true);
            }
        });
        btnAdoptions.setText("Adoptions");
        btnAdoptions.setBounds(10, 147, 112, 23);
        contentPane.add(btnAdoptions);

        JButton btnReports = new JButton();
        btnReports.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reportFrame.setVisible(true);
            }
        });
        btnReports.setText("Reports");
        btnReports.setBounds(10, 181, 112, 23);
        contentPane.add(btnReports);

        JButton btnRead = new JButton();
        btnRead.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                readFile();
            }
        });
        btnRead.setText("Read File");
        btnRead.setBounds(10, 227, 112, 23);
        contentPane.add(btnRead);

        JButton btnSave = new JButton();
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveFile();
            }
        });
        btnSave.setText("Save File");
        btnSave.setBounds(10, 261, 112, 23);
        contentPane.add(btnSave);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(135, 11, 540, 283);
        contentPane.add(scrollPane);

        logTA = new JTextArea();
        logTA.setEditable(false);
        scrollPane.setViewportView(logTA);

        readFile();
    }

    /**
     * Read file.
     */
    private void readFile() {
        try {
            system.readTxt(fileName);
        } catch (FileNotFoundException ex) {
            logTA.append(ex.getMessage() + "\n");
        } catch (IllegalArgumentException ex) {
            logTA.append(ex.getMessage() + "\n");
        }
    }

    /**
     * Save file.
     */
    private void saveFile() {
        try {
            system.saveTxt(fileName);
            logTA.append("File is saved: " + fileName + "\n");
        } catch (FileNotFoundException ex) {
            logTA.append(ex.getMessage() + "\n");
        }
    }

    /**
     * On pet shop event.
     *
     * @param e the e
     */
    @Override
    public void onPetShopEvent(PetShopEvent e) {
        logTA.append(e.getType() + ": " + e.getMessage() + "\n");
    }
}
