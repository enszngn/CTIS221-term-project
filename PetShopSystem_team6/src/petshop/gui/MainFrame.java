package petshop.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.FileNotFoundException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import petshop.event.PetShopEvent;
import petshop.interfaces.PetShopListener;
import petshop.system.PetShopSystem;

/** Provides navigation, file saving and an activity log updated by custom events. */
public class MainFrame extends JFrame implements PetShopListener {

    private PetShopSystem system;

    private JPanel contentPane;

    private JTextArea logTA;

    private final String fileName = "petshop.txt";

    private PetFrame petFrame;

    private SupplyFrame supplyFrame;

    private CustomerFrame customerFrame;

    private SaleFrame saleFrame;

    private AdoptionFrame adoptionFrame;

    private ReportFrame reportFrame;

    public MainFrame(PetShopSystem system) {
        this.system = system;

        petFrame = new PetFrame(system, this);
        supplyFrame = new SupplyFrame(system, this);
        customerFrame = new CustomerFrame(system, this);
        saleFrame = new SaleFrame(system, this);
        adoptionFrame = new AdoptionFrame(system, this);
        reportFrame = new ReportFrame(system, this);

        setTitle("Pet Shop");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 790, 420);
        setResizable(false);
        JFrame[] frames = {petFrame, supplyFrame, customerFrame, saleFrame, adoptionFrame, reportFrame};
        for (JFrame frame : frames) {
            frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
            frame.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    showMain(frame);
                }
            });
        }
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Pet Shop Management");
        lblTitle.setFont(lblTitle.getFont().deriveFont(java.awt.Font.BOLD, 18f));
        lblTitle.setBounds(20, 10, 500, 30);
        contentPane.add(lblTitle);
        JLabel lblLog = new JLabel("Activity log");
        lblLog.setBounds(215, 49, 500, 22);
        contentPane.add(lblLog);

        JButton btnPets = new JButton();
        btnPets.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                petFrame.refresh();
                openFrame(petFrame);
            }
        });
        btnPets.setText("Pets");
        btnPets.setBounds(20, 48, 175, 30);
        contentPane.add(btnPets);

        JButton btnSupplies = new JButton();
        btnSupplies.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                supplyFrame.refresh();
                openFrame(supplyFrame);
            }
        });
        btnSupplies.setText("Supplies");
        btnSupplies.setBounds(20, 85, 175, 30);
        contentPane.add(btnSupplies);

        JButton btnCustomers = new JButton();
        btnCustomers.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                customerFrame.refresh();
                openFrame(customerFrame);
            }
        });
        btnCustomers.setText("Customers");
        btnCustomers.setBounds(20, 122, 175, 30);
        contentPane.add(btnCustomers);

        JButton btnSales = new JButton();
        btnSales.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saleFrame.refresh();
                openFrame(saleFrame);
            }
        });
        btnSales.setText("Sales");
        btnSales.setBounds(20, 159, 175, 30);
        contentPane.add(btnSales);

        JButton btnAdoptions = new JButton();
        btnAdoptions.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adoptionFrame.refresh();
                openFrame(adoptionFrame);
            }
        });
        btnAdoptions.setText("Adoptions");
        btnAdoptions.setBounds(20, 196, 175, 30);
        contentPane.add(btnAdoptions);

        JButton btnReports = new JButton();
        btnReports.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reportFrame.refresh();
                openFrame(reportFrame);
            }
        });
        btnReports.setText("Reports");
        btnReports.setBounds(20, 233, 175, 30);
        contentPane.add(btnReports);

        JButton btnSave = new JButton();
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveFile();
            }
        });
        btnSave.setText("Save File");
        btnSave.setBounds(20, 286, 175, 30);
        contentPane.add(btnSave);
        JLabel lblSaveNote = new JLabel("Save before exiting.");
        lblSaveNote.setBounds(20, 323, 175, 22);
        contentPane.add(lblSaveNote);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(215, 75, 540, 278);
        contentPane.add(scrollPane);

        logTA = new JTextArea();
        logTA.setEditable(false);
        logTA.setLineWrap(true);
        logTA.setWrapStyleWord(true);
        logTA.setMargin(new java.awt.Insets(8, 8, 8, 8));
        scrollPane.setViewportView(logTA);

        system.addListener(this);
        readFile();
    }

    private void openFrame(JFrame frame) {
        setVisible(false);
        frame.setLocationRelativeTo(this);
        frame.setVisible(true);
    }

    public void showMain(JFrame frame) {
        frame.setVisible(false);
        setVisible(true);
    }

    private void readFile() {
        try {
            system.readTxt(fileName);
        } catch (FileNotFoundException ex) {
            logTA.append(ex.getMessage() + "\n");
        } catch (IllegalArgumentException ex) {
            logTA.append(ex.getMessage() + "\n");
        }
    }

    private void saveFile() {
        try {
            system.saveTxt(fileName);
            logTA.append("File is saved: " + fileName + "\n");
        } catch (FileNotFoundException ex) {
            logTA.append(ex.getMessage() + "\n");
        }
    }

    @Override
    public void onPetShopEvent(PetShopEvent e) {
        logTA.append(e.getMessage() + "\n\n");
        logTA.setCaretPosition(logTA.getDocument().getLength());
    }
}
