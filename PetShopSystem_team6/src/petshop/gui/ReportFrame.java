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

import petshop.system.PetShopSystem;

/** Displays species, revenue and transaction reports from the System class. */
public class ReportFrame extends JFrame {

    private PetShopSystem system;
    private JPanel contentPane;
    private JComboBox<String> reportCMB;
    private JTextArea outputTA;
    
    MainFrame mF;

    public ReportFrame(PetShopSystem system, MainFrame mainFrame) {
    	mF = mainFrame;
        this.system = system;
        setTitle("Reports");
        setBounds(100, 100, 850, 500);
        setResizable(false);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitle = new JLabel("Reports");
        lblTitle.setBounds(20, 10, 480, 22);
        contentPane.add(lblTitle);
        lblTitle.setFont(lblTitle.getFont().deriveFont(java.awt.Font.BOLD, 15f));
        JButton btnBack = new JButton("Back to Menu");
        btnBack.setBounds(675, 10, 135, 28);
        btnBack.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	mF.setVisible(true);
                setVisible(false);
            }
        });
        contentPane.add(btnBack);
        JLabel lblReport = new JLabel("Report:");
        lblReport.setBounds(20, 65, 100, 22);
        contentPane.add(lblReport);
        reportCMB = new JComboBox<String>(new String[] {"Sales Report", "Adoption History", "Money Summary", "Dogs", "Cats", "Birds"});
        reportCMB.setBounds(120, 65, 300, 24);
        contentPane.add(reportCMB);
        JButton btnShow = new JButton("Show Report");
        btnShow.setBounds(435, 63, 180, 28);
        btnShow.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showReport();
            }
        });
        contentPane.add(btnShow);
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 110, 805, 330);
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
        outputTA.setText("");
        outputTA.setCaretPosition(0);
    }

    private void showReport() {
        String choice = reportCMB.getSelectedItem().toString();
        if (choice.equals("Sales Report")) {
            outputTA.setText(system.displaySales());
        } else if (choice.equals("Adoption History")) {
            outputTA.setText(system.displayAdoptions());
        } else if (choice.equals("Money Summary")) {
            outputTA.setText(system.displayMoneySummary());
        } else if (choice.equals("Dogs")) {
            outputTA.setText(system.displayPetsBySpecies("Dog"));
        } else if (choice.equals("Cats")) {
            outputTA.setText(system.displayPetsBySpecies("Cat"));
        } else {
            outputTA.setText(system.displayPetsBySpecies("Bird"));
        }
        outputTA.setCaretPosition(0);
    }
}
