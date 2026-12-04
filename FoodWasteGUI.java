/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FoodWasteTracker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
/*
 * main menu
 * Author: Ryan Omoikhudu 
 */


public class FoodWasteGUI extends JFrame {

    private CardLayout cards = new CardLayout();
    private JPanel cardPanel = new JPanel(cards);

    // Backend
    private WasteTracker tracker = new WasteTracker();

    // Add-form fields
    private JTextField nameFld = new JTextField();
    private JTextField qtyFld  = new JTextField();
    private JTextField expFld  = new JTextField();
    private JComboBox<String> typeBox   = new JComboBox<>(new String[]{"Perishable", "Non-perishable"});
    private JComboBox<String> reasonBox = new JComboBox<>(new String[]{"Expired", "Spoiled", "Over-bought"});

    // Search-form
    private JTextField searchFld = new JTextField(15);
    private DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Food", "Qty", "Expiry", "Reason"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private JTable table = new JTable(tableModel);

    // Recipe details
    private JTextArea recipeDetails = new JTextArea();

    public FoodWasteGUI() {
        super("Food Waste Tracker");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        cardPanel.add(buildMenu(), "menu");
        cardPanel.add(buildAddForm(), "add");
        cardPanel.add(buildSearchForm(), "search");
        cardPanel.add(buildRecipeForm(), "recipe");
        setContentPane(cardPanel);
        pack();
        setLocationRelativeTo(null);
    }

    //MENU 
    private JPanel buildMenu() {
        JPanel p = new JPanel(new GridLayout(5, 1, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(40, 80, 40, 80));
        JLabel title = new JLabel("Food Waste Tracker", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        p.add(title);
        JButton addBtn = new JButton("Record Wasted Food");
        JButton searchBtn = new JButton("Search / Delete Records");
        JButton recipeBtn = new JButton("Recipes & Storage Tips");
        JButton backBtn = new JButton("Back to Main Menu");
        p.add(addBtn); p.add(searchBtn); p.add(recipeBtn); p.add(backBtn);
        addBtn.addActionListener(e -> cards.show(cardPanel, "add"));
        searchBtn.addActionListener(e -> {
            refreshTable(tracker.getAll());
            cards.show(cardPanel, "search");
        });
        recipeBtn.addActionListener(e -> cards.show(cardPanel, "recipe"));
        backBtn.addActionListener(e -> goToMainMenu());
        return p;
    }

    //ADD FORM 
    private JPanel buildAddForm() {
        JPanel p = new JPanel(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        form.add(new JLabel("Food Name:")); form.add(nameFld);
        form.add(new JLabel("Quantity:"));  form.add(qtyFld);
        form.add(new JLabel("Expiry (dd/mm/yyyy):")); form.add(expFld);
        form.add(new JLabel("Food Type:")); form.add(typeBox);
        form.add(new JLabel("Reason:"));    form.add(reasonBox);
        p.add(form, BorderLayout.NORTH);

        JPanel south = new JPanel();
        JButton saveBtn  = new JButton("Save");
        JButton backBtn  = new JButton("Back");
        south.add(saveBtn); south.add(backBtn);
        p.add(south, BorderLayout.SOUTH);

        saveBtn.addActionListener(e -> handleSave());
        backBtn.addActionListener(e -> cards.show(cardPanel, "menu"));
        return p;
    }

    private void handleSave() {
        String name   = nameFld.getText().trim();
        String qtyTxt = qtyFld.getText().trim();
        String exp    = expFld.getText().trim();

        if (name.isEmpty() || qtyTxt.isEmpty() || exp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }
        if (name.contains("|")) {
            JOptionPane.showMessageDialog(this,
                    "Food name cannot contain the '|' character.");
            return;
        }
        // NEW: also reject '|' in the expiry field so the saved record
        // isn't silently dropped on the next load.
        if (exp.contains("|")) {
            JOptionPane.showMessageDialog(this,
                    "Expiry date cannot contain the '|' character.");
            return;
        }
        int qty;
        try {
            qty = Integer.parseInt(qtyTxt);
            if (qty <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Quantity must be a positive whole number.");
            return;
        }

        FoodItem food = typeBox.getSelectedIndex() == 0
                ? new PerishableFood(name, qty, exp)
                : new NonPerishableFood(name, qty, exp);

        WasteRecord rec = new WasteRecord(food, (String) reasonBox.getSelectedItem());
        tracker.addRecord(rec);

        JOptionPane.showMessageDialog(this,
                "Record saved.\n\n" +
                "Storage advice: " + food.getStorageAdvice() + "\n" +
                "Reduction tip:  " + rec.getReductionTip());

        nameFld.setText("");
        qtyFld.setText("");
        expFld.setText("");
    }

    //functionality for search, show all, delete and back buttons
    private JPanel buildSearchForm() {
        JPanel p = new JPanel(new BorderLayout(8, 8));
        JPanel top = new JPanel();
        top.add(new JLabel("Search:"));
        top.add(searchFld);
        JButton sBtn = new JButton("Search");
        JButton aBtn = new JButton("Show All");
        top.add(sBtn); top.add(aBtn);
        p.add(top, BorderLayout.NORTH);
        p.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel south = new JPanel();
        JButton delBtn  = new JButton("Delete Selected");
        JButton backBtn = new JButton("Back");
        south.add(delBtn); south.add(backBtn);
        p.add(south, BorderLayout.SOUTH);

        sBtn.addActionListener(e -> refreshTable(tracker.search(searchFld.getText().trim())));
        aBtn.addActionListener(e -> refreshTable(tracker.getAll()));
        delBtn.addActionListener(e -> handleDelete());
        backBtn.addActionListener(e -> cards.show(cardPanel, "menu"));
        return p;
    }

    private void handleDelete() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a record to delete.");
            return;
        }
        int id = ((Number) tableModel.getValueAt(row, 0)).intValue();
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete record " + id + "?", "Confirm",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            tracker.delete(id);
            // NEW: keep the current search filter after deleting instead of
            // resetting the table to "Show All".
            String kw = searchFld.getText().trim();
            if (kw.isEmpty()) {
                refreshTable(tracker.getAll());
            } else {
                refreshTable(tracker.search(kw));
            }
        }
    }

    private void refreshTable(ArrayList<WasteRecord> list) {
        tableModel.setRowCount(0);
        for (WasteRecord r : list) {
            tableModel.addRow(new Object[]{
                    r.getId(),
                    r.getFood().getFoodName(),
                    r.getFood().getQuantity(),
                    r.getFood().getExpiryDate(),
                    r.getWasteReason()
            });
        }
    }

    // Recipe Form layout 
    private JPanel buildRecipeForm() {
        JPanel p = new JPanel(new BorderLayout(8, 8));

        DefaultListModel<Recipe> m = new DefaultListModel<>();
        for (Recipe r : tracker.getRecipes()) m.addElement(r);
        JList<Recipe> list = new JList<>(m);
        p.add(new JScrollPane(list), BorderLayout.WEST);

        recipeDetails.setEditable(false);
        recipeDetails.setLineWrap(true);
        recipeDetails.setWrapStyleWord(true);
        p.add(new JScrollPane(recipeDetails), BorderLayout.CENTER);

        JButton backBtn = new JButton("Back");
        p.add(backBtn, BorderLayout.SOUTH);

        list.addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            Recipe r = list.getSelectedValue();
            if (r != null) {
                recipeDetails.setText(
                        r.getName() + "\n\n" +
                        "Ingredients:\n" + r.getIngredients() + "\n\n" +
                        "Instructions:\n" + r.getInstructions());
                recipeDetails.setCaretPosition(0);
            }
        });

        backBtn.addActionListener(e -> cards.show(cardPanel, "menu"));
        return p;
    }

    // returns to the group's main menu card
    private void goToMainMenu() {
        // NEW: close this window, but only open a fresh ZeroHunger if one
        // isn't already on screen. This avoids piling up duplicate main
        // menu windows every time the user goes back and forth.
        dispose();
        boolean alreadyOpen = false;
        for (Window w : Window.getWindows()) {
            if (w instanceof zerohunger.ZeroHunger && w.isShowing()) {
                alreadyOpen = true;
                break;
            }
        }
        if (!alreadyOpen) {
            new zerohunger.ZeroHunger().setVisible(true);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FoodWasteGUI().setVisible(true));
    }
}