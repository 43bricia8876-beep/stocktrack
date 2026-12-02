package storeinventory;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.Collection;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * A graphical interface for viewing, selling, and restocking inventory.
 */
public class InventoryGUI extends JFrame {
    private static final long serialVersionUID = 1L;

    private final Store store;
    private final JTextField productIdField = new JTextField(10);
    private final JTextField quantityField = new JTextField(6);
    private final JTextArea inventoryDisplay = new JTextArea(18, 50);

    public InventoryGUI() {
        super("Store Inventory");
        store = createSampleStore();

        inventoryDisplay.setEditable(false);

        JButton sellButton = new JButton("Sell");
        JButton restockButton = new JButton("Restock");
        JButton clearButton = new JButton("Clear");

        sellButton.addActionListener(event -> sellProduct());
        restockButton.addActionListener(event -> restockProduct());
        clearButton.addActionListener(event -> clearFields());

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

        refreshInventory();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Creates the inventory initially displayed in the GUI.
     *
     * @return a Store containing the initial sample products
     */
    private static Store createSampleStore() {
        Store sampleStore = new Store();

        sampleStore.addProduct(
                new ElectronicsProduct("E1", "Headphones", 49.99, 10, 12));
        sampleStore.addProduct(
                new GroceryProduct("G1", "Apples", 1.25, 30, "2026-12-31"));
        sampleStore.addProduct(
                new ClothingProduct("C1", "T-Shirt", 19.99, 20, "M"));

        return sampleStore;
    }

    /**
     * Decreases stock and completes a sale.
     */
    private void sellProduct() {
        try {
            String id = readProductId();
            int quantity = readQuantity();
            Order order = store.sellProduct(id, quantity);

            JOptionPane.showMessageDialog(
                    this,
                    String.format(
                            "Sale complete%nProduct: %s%nQuantity: %d%n"
                                    + "Total: $%.2f",
                            order.getItems().get(0).getProductName(),
                            quantity,
                            order.getTotal()),
                    "Sale",
                    JOptionPane.INFORMATION_MESSAGE);

            refreshInventory();
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    /**
     * Restocks the entered quantity of the entered product.
     */
    private void restockProduct() {
        try {
            String id = readProductId();
            int quantity = readQuantity();

            store.restockProduct(id, quantity);
            Product product = store.findProduct(id);

            JOptionPane.showMessageDialog(
                    this,
                    "Restock complete." + System.lineSeparator()
                            + product.getName() + " stock is now "
                            + product.getQuantityInStock() + ".",
                    "Restock",
                    JOptionPane.INFORMATION_MESSAGE);

            refreshInventory();
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    private String readProductId() {
        String id = productIdField.getText().trim();

        if (id.isEmpty()) {
            throw new IllegalArgumentException("Enter a product ID.");
        }

        return id;
    }

    private int readQuantity() {
        String text = quantityField.getText().trim();

        if (text.isEmpty()) {
            throw new IllegalArgumentException("Enter a quantity.");
        }

        try {
            int quantity = Integer.parseInt(text);

            if (quantity <= 0) {
                throw new IllegalArgumentException(
                        "Quantity must be greater than zero.");
            }

            return quantity;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                    "Enter a whole number for quantity.");
        }
    }

    private void clearFields() {
        productIdField.setText("");
        quantityField.setText("");
        productIdField.requestFocusInWindow();
    }

    /**
     * Refreshes the inventory display.
     */
    private void refreshInventory() {
        StringBuilder text = new StringBuilder("Current inventory:\n\n");
        Collection<Product> products = store.getProducts();

        for (Product product : products) {
            text.append(String.format(
                    "%s — %s | $%.2f | In stock: %d",
                    product.getId(),
                    product.getName(),
                    product.getPrice(),
                    product.getQuantityInStock()));

            if (product instanceof ElectronicsProduct) {
                ElectronicsProduct electronics =
                        (ElectronicsProduct) product;
                text.append(" | Warranty: ")
                        .append(electronics.getWarrantyMonths())
                        .append(" months");
            } else if (product instanceof GroceryProduct) {
                GroceryProduct grocery = (GroceryProduct) product;
                text.append(" | Expires: ")
                        .append(grocery.getExpirationDate());
            } else if (product instanceof ClothingProduct) {
                ClothingProduct clothing = (ClothingProduct) product;
                text.append(" | Size: ")
                        .append(clothing.getSize());
            }

            text.append(System.lineSeparator());
        }

        inventoryDisplay.setText(text.toString());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Unable to complete",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InventoryGUI gui = new InventoryGUI();
            gui.setVisible(true);
        });
    }
}
