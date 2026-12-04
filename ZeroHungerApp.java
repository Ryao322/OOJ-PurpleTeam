package zerohunger;

import javax.swing.*;

public class ZeroHungerApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ZeroHunger().setVisible(true));
    }
}