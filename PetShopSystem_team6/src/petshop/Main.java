package petshop;

import petshop.gui.MainFrame;
import petshop.system.PetShopSystem;

// TODO: Auto-generated Javadoc
/**
 * The Class Main.
 */
public class Main {

    /**
     * The main method.
     *
     * @param args the arguments
     */
    public static void main(String[] args) {
        PetShopSystem system = new PetShopSystem();
        MainFrame frame = new MainFrame(system);
        frame.setVisible(true);
    }
}
