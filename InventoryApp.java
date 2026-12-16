package storeinventory;

import javax.swing.SwingUtilities;

public class InventoryApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Store store = new Store();

            store.addProduct(
                    new ElectronicsProduct("E1", "Headphones", 49.99, 10, 12));
            store.addProduct(
                    new GroceryProduct("G1", "Apples", 1.25, 30, "2026-12-31"));
            store.addProduct(
                    new ClothingProduct("C1", "T-Shirt", 19.99, 20, "M"));

            InventoryView view = new InventoryView();
            new InventoryController(store, view);
            view.setVisible(true);
        });
    }
}