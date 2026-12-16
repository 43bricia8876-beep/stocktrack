package storeinventory;

import java.util.Collection;

import javax.swing.JOptionPane;

public class InventoryController {
    private final Store store;
    private final InventoryView view;

    public InventoryController(Store store, InventoryView view) {
        this.store = store;
        this.view = view;

        view.getSellButton().addActionListener(event -> sellProduct());
        view.getRestockButton().addActionListener(event -> restockProduct());
        view.getClearButton().addActionListener(event -> clearFields());

        refreshInventory();
    }

    private void sellProduct() {
        try {
            String id = readProductId();
            int quantity = readQuantity();
            Order order = store.sellProduct(id, quantity);
            OrderItem item = order.getItems().get(0);

            JOptionPane.showMessageDialog(
                    view,
                    "Sale complete.\nProduct: " + item.getProductName()
                            + "\nQuantity: " + item.getQuantity()
                            + String.format("\nTotal: $%.2f", order.getTotal()),
                    "Sale",
                    JOptionPane.INFORMATION_MESSAGE);

            refreshInventory();
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    private void restockProduct() {
        try {
            String id = readProductId();
            int quantity = readQuantity();

            store.restockProduct(id, quantity);
            Product product = store.findProduct(id);

            JOptionPane.showMessageDialog(
                    view,
                    "Restock complete.\n" + product.getName()
                            + " stock is now "
                            + product.getQuantityInStock() + ".",
                    "Restock",
                    JOptionPane.INFORMATION_MESSAGE);

            refreshInventory();
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
        }
    }

    private String readProductId() {
        String id = view.getProductIdField().getText().trim();

        if (id.isEmpty()) {
            throw new IllegalArgumentException("Enter a product ID.");
        }

        return id;
    }

    private int readQuantity() {
        String text = view.getQuantityField().getText().trim();

        if (text.isEmpty()) {
            throw new IllegalArgumentException("Enter a quantity.");
        }

        final int quantity;
        try {
            quantity = Integer.parseInt(text);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(
                    "Enter a whole number for quantity.");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero.");
        }

        return quantity;
    }

    private void clearFields() {
        view.getProductIdField().setText("");
        view.getQuantityField().setText("");
        view.getProductIdField().requestFocusInWindow();
    }

    private void refreshInventory() {
        StringBuilder text = new StringBuilder("Current inventory:\n\n");
        Collection<Product> products = store.getProducts();

        for (Product product : products) {
            text.append(product.getId())
                    .append(" | ")
                    .append(product.getName())
                    .append(String.format(" | $%.2f", product.getPrice()))
                    .append(" | In stock: ")
                    .append(product.getQuantityInStock());

            if (product instanceof ElectronicsProduct) {
                ElectronicsProduct item = (ElectronicsProduct) product;
                text.append(" | Warranty: ")
                        .append(item.getWarrantyMonths()).append(" months");
            } else if (product instanceof GroceryProduct) {
                GroceryProduct item = (GroceryProduct) product;
                text.append(" | Expires: ").append(item.getExpirationDate());
            } else if (product instanceof ClothingProduct) {
                ClothingProduct item = (ClothingProduct) product;
                text.append(" | Size: ").append(item.getSize());
            }

            text.append(System.lineSeparator());
        }

        view.getInventoryDisplay().setText(text.toString());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                view, message, "Unable to complete",
                JOptionPane.ERROR_MESSAGE);
    }
}