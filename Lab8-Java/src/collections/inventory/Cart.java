package collections.inventory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

public class Cart {
    public enum Type { PHYSICAL, VIRTUAL }
    public enum State { ACTIVE, CHECKED_OUT, ABANDONED }
    private final int id;
    private final Map<String, Integer> products = new LinkedHashMap<>();
    private final LocalDate date;
    private final Type type;
    private final Map<String, InventoryItem> inventory;
    private State state = State.ACTIVE;
    private String receipt;
    Cart(int id, Type type, LocalDate date, Map<String, InventoryItem> inventory) {
        this.id = id; this.type = Objects.requireNonNull(type); this.date = Objects.requireNonNull(date);
        this.inventory = inventory;
    }
    public int getId() { return id; }
    public Type getType() { return type; }
    public LocalDate getDate() { return date; }
    public State getState() { return state; }
    public Map<String, Integer> getProducts() { return Collections.unmodifiableMap(products); }
    private void requireActive() {
        if (state != State.ACTIVE) throw new IllegalStateException("Cart is " + state);
    }
    private InventoryItem item(String sku) {
        InventoryItem item = inventory.get(sku);
        if (item == null) throw new IllegalArgumentException("Unknown SKU: " + sku);
        return item;
    }
    public boolean addItem(String sku, int quantity) {
        requireActive();
        InventoryItem item = item(sku);
        if (!item.reserveItem(quantity)) return false;
        products.merge(sku, quantity, Integer::sum);
        return true;
    }
    public boolean removeItem(String sku, int quantity) {
        requireActive();
        if (quantity < 1) throw new IllegalArgumentException("Quantity must be positive");
        int held = products.getOrDefault(sku, 0);
        if (quantity > held) return false;
        item(sku).releaseItem(quantity);
        if (held == quantity) products.remove(sku); else products.put(sku, held - quantity);
        return true;
    }
    public BigDecimal total() {
        return products.entrySet().stream().map(entry -> item(entry.getKey()).getSalesPrice()
                .multiply(BigDecimal.valueOf(entry.getValue()))).reduce(new BigDecimal("0.00"), BigDecimal::add);
    }
    public String salesSlip() {
        if (receipt != null) return receipt;
        StringBuilder slip = new StringBuilder("Cart " + id + " (" + type + ", " + date + ")\n");
        products.forEach((sku, quantity) -> slip.append("%s x%d @ %s = %s%n".formatted(
                item(sku).getProduct().name(), quantity, item(sku).getSalesPrice(),
                item(sku).getSalesPrice().multiply(BigDecimal.valueOf(quantity)))));
        return slip.append("Total: ").append(total()).append('\n').toString();
    }
    public void printSalesSlip() { System.out.print(salesSlip()); }
    String checkOut() {
        requireActive();
        String result = salesSlip();
        products.forEach((sku, quantity) -> item(sku).sellItem(quantity));
        receipt = result;
        state = State.CHECKED_OUT;
        return receipt;
    }
    void abandon() {
        requireActive();
        products.forEach((sku, quantity) -> item(sku).releaseItem(quantity));
        products.clear();
        state = State.ABANDONED;
    }
}
