package petshop;

import petshop.gui.MainFrame;
import petshop.system.PetShopSystem;

// Starts the program.
public class Main {

    // Creates an empty system and opens the main window.
    // Note: the data is not saved; everything is lost when the program closes.
    public static void main(String[] args) {
        PetShopSystem system = new PetShopSystem();
        MainFrame frame = new MainFrame(system);
        frame.setVisible(true);
    }
}
