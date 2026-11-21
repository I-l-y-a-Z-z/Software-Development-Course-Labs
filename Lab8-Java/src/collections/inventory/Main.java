package collections.inventory;

import common.DataFiles;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws IOException {
        Store store = new Store();
        for (Product product : ProductData.load(DataFiles.find("ProductData.txt")))
            store.addInventory(new InventoryItem(product, 20, 30, 5, new BigDecimal("2.50")));
        System.out.println("Produce aisle: " + store.listProductsByCategory(Category.PRODUCE));
        Cart physical = store.createCart(Cart.Type.PHYSICAL, LocalDate.now());
        physical.addItem("A100", 16); // Checkout reaches the reorder threshold.
        physical.addItem("M201", 2);
        physical.removeItem("M201", 1);
        Cart virtual = store.createCart(Cart.Type.VIRTUAL, LocalDate.now().minusDays(1));
        virtual.addItem("B100", 3);
        Cart oldPhysical = store.createCart(Cart.Type.PHYSICAL, LocalDate.now().minusDays(1));
        oldPhysical.addItem("C333", 2);
        System.out.println("Abandoned outdated carts: " + store.manageStoreCarts());
        System.out.print(store.checkOutCart(physical.getId()));
        System.out.println("Inventory after sale and automatic reorder:");
        store.getInventory().values().forEach(System.out::println);
    }
}
