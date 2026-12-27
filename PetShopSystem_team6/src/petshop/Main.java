package petshop;

import petshop.gui.MainFrame;
import petshop.system.PetShopSystem;

// Starts the program.
public class Main {

    // Creates an empty system and opens the main window.
    // Note: MainFrame reads the saved data from petshop.txt. New data is saved with the "Save File" button.
    public static void main(String[] args) {
        PetShopSystem system = new PetShopSystem();
        MainFrame frame = new MainFrame(system);
        frame.setVisible(true);
    }
}
