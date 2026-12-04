package zerohunger;

import javax.swing.*;
import java.awt.*;
import FoodWasteTracker.FoodWasteGUI;
import FoodAllergy.foodallergies.AllergyDashboard;
import benita.oops.benitaca.FoodBankHomePageGUI;

/**
 * @author Group (Benita, Ryan, Marie Noela)
 * Main page for the application. Lets the user navigate to each module.
 */
public class ZeroHunger extends JFrame {

    private JLabel titleLabel;
    private JLabel statusLabel;
    private JButton wasteTrackerBtn;
    private JButton foodBankBtn;
    private JButton allergyBtn;
    private JButton exitBtn;

    public ZeroHunger() {
        super("ZeroHunger");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Use a plain content panel with null layout (same as before)
        JPanel content = new JPanel(null);
        content.setPreferredSize(new Dimension(900, 400));
        setContentPane(content);

        statusLabel = new JLabel("Choose an option to get started.", SwingConstants.CENTER);
        statusLabel.setBounds(50, 310, 800, 25);
        content.add(statusLabel);

        titleLabel = new JLabel("ZeroHunger Main Menu", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 22));
        titleLabel.setBounds(50, 30, 800, 40);
        content.add(titleLabel);

        // 1. FOOD WASTE TRACKER
        wasteTrackerBtn = new JButton("1. Food Waste Tracker");
        wasteTrackerBtn.setBounds(40, 120, 260, 60);
        wasteTrackerBtn.addActionListener(e -> {
            statusLabel.setText("Opening Food Waste Tracker...");
            runFoodWasteGUI();
        });
        content.add(wasteTrackerBtn);

        // 2. COMMUNITY FOOD BANK DIRECTORY
        foodBankBtn = new JButton("2. Community Food Bank Directory");
        foodBankBtn.setBounds(320, 120, 260, 60);
        foodBankBtn.addActionListener(e -> {
            statusLabel.setText("Opening Food Bank Directory...");
            runFoodBankHomePageGUI();
        });
        content.add(foodBankBtn);

        // 3. ALLERGY & DIETARY REQUIREMENTS
        allergyBtn = new JButton("3. Allergy & Dietary Requirements");
        allergyBtn.setBounds(600, 120, 260, 60);
        allergyBtn.addActionListener(e -> {
            statusLabel.setText("Opening Allergy & Dietary Requirements...");
            runAllergyDashboard();
        });
        content.add(allergyBtn);

        exitBtn = new JButton("Exit");
        exitBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        exitBtn.setBounds(40, 220, 820, 60);
        exitBtn.addActionListener(e -> handleExit());
        content.add(exitBtn);

        pack();
        setLocationRelativeTo(null);
    }

    // 1. FOOD WASTE TRACKER
    private void runFoodWasteGUI() {
        new FoodWasteGUI().setVisible(true);
    }

    // 2. COMMUNITY FOOD BANK DIRECTORY
    private void runFoodBankHomePageGUI() {
        new FoodBankHomePageGUI().setVisible(true);
        JOptionPane.showMessageDialog(this, "Community Food Bank.");
    }

    // 3. ALLERGY & DIETARY REQUIREMENTS
    private void runAllergyDashboard() {
        new AllergyDashboard().setVisible(true);
        JOptionPane.showMessageDialog(this, "Allergy & Dietary Requirements.");
    }

    // EXIT
    private void handleExit() {
        int confirm = JOptionPane.showConfirmDialog(
                this, "Are you sure you want to exit?", "Confirm Exit",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this, "Thank you for using ZeroHunger.");
            System.exit(0);
        }
    }
}