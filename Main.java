/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodWasteTracker.FoodWasteTracker;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Temporary launcher — only used to test this section on its own.
 * Author: Ryan Omoikhudu
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Food Waste Tracker");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.add(new FoodWasteGUI());
            f.setSize(760, 540);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}