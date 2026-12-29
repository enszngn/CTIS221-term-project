package petshop;

import petshop.gui.MainFrame;
import petshop.system.PetShopSystem;

/** Starts the Swing application. */
public class Main {

    public static void main(String[] args) {
        PetShopSystem system = new PetShopSystem();
        MainFrame frame = new MainFrame(system);
        frame.setVisible(true);
    }
}
