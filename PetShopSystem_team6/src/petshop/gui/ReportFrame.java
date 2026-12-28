package petshop.gui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;
import javax.swing.text.DefaultCaret;

import petshop.system.PetShopSystem;

// TODO: Auto-generated Javadoc
/**
 * The Class ReportFrame.
 */
public class ReportFrame extends JFrame {

    /** The system. */
    private PetShopSystem system;

    /** The content pane. */
    private JPanel contentPane;
    
    /** The report CMB. */
    private JComboBox<String> reportCMB;
    
    /** The output TA. */
    private JTextArea outputTA;

    /**
     * Instantiates a new report frame.
     *
     * @param system the system
     */
    public ReportFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Reports");
        setBounds(100, 100, 596, 341);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblReport = new JLabel();
        lblReport.setText("Report:");
        lblReport.setBounds(10, 14, 200, 14);
        contentPane.add(lblReport);

        reportCMB = new JComboBox<String>(new String[] {"Sales Report", "Dogs", "Cats", "Birds",
                "Money Summary", "Discounts"});
        reportCMB.setBounds(210, 11, 170, 22);
        contentPane.add(reportCMB);

        JButton btnShow = new JButton();
        btnShow.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showReport();
            }
        });
        btnShow.setText("Show");
        btnShow.setBounds(10, 48, 95, 23);
        contentPane.add(btnShow);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 101, 560, 190);
        contentPane.add(scrollPane);

        outputTA = new JTextArea();
        outputTA.setEditable(false);
        // keeps the view at the top when a long text is shown
        ((DefaultCaret) outputTA.getCaret()).setUpdatePolicy(DefaultCaret.NEVER_UPDATE);
        scrollPane.setViewportView(outputTA);
    }

    /**
     * Show report.
     */
    private void showReport() {
        String choice = reportCMB.getSelectedItem().toString();
        if (choice.equals("Sales Report")) {
            outputTA.setText(system.generateSalesReport().generate());
        } else if (choice.equals("Dogs")) {
            outputTA.setText(system.listToText(system.getPetsBySpecies("Dog")));
        } else if (choice.equals("Cats")) {
            outputTA.setText(system.listToText(system.getPetsBySpecies("Cat")));
        } else if (choice.equals("Birds")) {
            outputTA.setText(system.listToText(system.getPetsBySpecies("Bird")));
        } else if (choice.equals("Money Summary")) {
            outputTA.setText("Total Revenue= " + system.calculateTotalRevenue() + " TL\n"
                    + "Inventory Value= " + system.calculateInventoryValue() + " TL\n"
                    + "Monthly Care Cost= " + system.calculateTotalCareCost() + " TL");
        } else {
            outputTA.setText("Items with discount= " + system.applyDiscounts());
        }
    }
}
