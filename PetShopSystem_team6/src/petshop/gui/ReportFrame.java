package petshop.gui;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

import petshop.system.PetShopSystem;

// Frame for reports and calculations.
public class ReportFrame extends JFrame {

    private PetShopSystem system;

    private JComboBox<String> cbReport = new JComboBox<>(new String[] {
        "Sales Report", "Dogs", "Cats", "Birds", "Money Summary", "Discounts"});
    private JTextArea taOutput = new JTextArea(12, 60);

    // Builds the window: the form fields, the buttons and the text area,
    // and connects every button to its method with a lambda.
    public ReportFrame(PetShopSystem system) {
        this.system = system;
        setTitle("Reports");

        JButton btnShow = new JButton("Show");
        JPanel pnlTop = new JPanel();
        pnlTop.add(cbReport);
        pnlTop.add(btnShow);

        taOutput.setEditable(false);
        add(pnlTop, BorderLayout.NORTH);
        add(new JScrollPane(taOutput), BorderLayout.CENTER);

        btnShow.addActionListener(e -> showReport());

        pack();
    }

    // Shows the report chosen in the combo box: the sales report, the pets of one
    // species, the money summary (revenue, inventory value, care cost) or the number
    // of discounted items.
    // Note: with no data the lists show [] and the money values show 0.0.
    private void showReport() {
        String choice = cbReport.getSelectedItem().toString();
        if (choice.equals("Sales Report")) {
            taOutput.setText(system.generateSalesReport().generate());
        } else if (choice.equals("Dogs")) {
            taOutput.setText(system.getPetsBySpecies("Dog").toString());
        } else if (choice.equals("Cats")) {
            taOutput.setText(system.getPetsBySpecies("Cat").toString());
        } else if (choice.equals("Birds")) {
            taOutput.setText(system.getPetsBySpecies("Bird").toString());
        } else if (choice.equals("Money Summary")) {
            taOutput.setText("Total Revenue= " + system.calculateTotalRevenue() + " TL\n"
                    + "Inventory Value= " + system.calculateInventoryValue() + " TL\n"
                    + "Monthly Care Cost= " + system.calculateTotalCareCost() + " TL");
        } else {
            taOutput.setText("Items with discount= " + system.applyDiscounts());
        }
    }
}
