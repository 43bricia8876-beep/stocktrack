package storeinventory;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.*;

public class InventoryView extends JFrame {
    private static final long serialVersionUID = 1L;

    private final JTextField productIdField;
    private final JTextField quantityField;
    private final JTextArea inventoryDisplay;
    private final JButton sellButton;
    private final JButton restockButton;
    private final JButton clearButton;

    public InventoryView() {
        super("Store Inventory");

        productIdField = new JTextField(10);
        quantityField = new JTextField(6);
        inventoryDisplay = new JTextArea(12, 40);
        inventoryDisplay.setEditable(false);
        inventoryDisplay.setText("Current inventory will appear here.");

        sellButton = new JButton("Sell");
        restockButton = new JButton("Restock");
        clearButton = new JButton("Clear");

        JPanel controls = new JPanel(new FlowLayout());
        controls.add(new JLabel("Product ID:"));
        controls.add(productIdField);
        controls.add(new JLabel("Quantity:"));
        controls.add(quantityField);
        controls.add(sellButton);
        controls.add(restockButton);
        controls.add(clearButton);

        setLayout(new BorderLayout(8, 8));
        add(controls, BorderLayout.NORTH);
        add(new JScrollPane(inventoryDisplay), BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    public JTextField getProductIdField() {
        return productIdField;
    }

    public JTextField getQuantityField() {
        return quantityField;
    }

    public JTextArea getInventoryDisplay() {
        return inventoryDisplay;
    }

    public JButton getSellButton() {
        return sellButton;
    }

    public JButton getRestockButton() {
        return restockButton;
    }

    public JButton getClearButton() {
        return clearButton;
    }
}
