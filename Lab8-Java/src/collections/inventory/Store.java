package collections.inventory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

public class Store {
    private final Map<String, InventoryItem> inventory = new TreeMap<>();
    private final Map<Integer, Cart> carts = new LinkedHashMap<>();
    private final Map<Category, Set<Product>> aisleInventory = new EnumMap<>(Category.class);
    private int nextCartId = 1;
    public void addInventory(InventoryItem item) {
        Product product = item.getProduct();
        if (inventory.putIfAbsent(product.sku(), item) != null)
            throw new IllegalArgumentException("Duplicate SKU: " + product.sku());
        aisleInventory.computeIfAbsent(product.category(), key -> new LinkedHashSet<>()).add(product);
    }
    public Map<String, InventoryItem> getInventory() { return Collections.unmodifiableMap(inventory); }
    public Map<Integer, Cart> getCarts() { return Collections.unmodifiableMap(carts); }
    public List<Product> listProductsByCategory(Category category) {
        return List.copyOf(aisleInventory.getOrDefault(category, Set.of()));
    }
    public Cart createCart(Cart.Type type, LocalDate date) {
        Cart cart = new Cart(nextCartId++, type, date, Collections.unmodifiableMap(inventory));
        carts.put(cart.getId(), cart);
        return cart;
    }
    private Cart cart(int id) {
        Cart cart = carts.get(id);
        if (cart == null) throw new IllegalArgumentException("Unknown active cart: " + id);
        return cart;
    }
    public String checkOutCart(int id) {
        Cart cart = cart(id);
        String receipt = cart.checkOut();
        carts.remove(id);
        return receipt;
    }
    public void abandonCart(int id) {
        cart(id).abandon();
        carts.remove(id);
    }
    public int abandonCarts(LocalDate today) {
        Objects.requireNonNull(today);
        List<Integer> expired = carts.values().stream().filter(cart -> !cart.getDate().equals(today))
                .map(Cart::getId).toList();
        expired.forEach(this::abandonCart);
        return expired.size();
    }
    public int manageStoreCarts() { return abandonCarts(LocalDate.now()); }
}
