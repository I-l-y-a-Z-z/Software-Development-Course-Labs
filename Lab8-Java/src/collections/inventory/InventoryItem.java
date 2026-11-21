package collections.inventory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class InventoryItem {
    private final Product product;
    private int qtyTotal;
    private int qtyReserved;
    private final int qtyReorder;
    private final int qtyLow;
    private BigDecimal salesPrice;
    public InventoryItem(Product product, int total, int reorder, int low, BigDecimal price) {
        if (total < 0 || reorder < 1 || low < 0) throw new IllegalArgumentException("Invalid stock levels");
        this.product = Objects.requireNonNull(product);
        qtyTotal = total; qtyReorder = reorder; qtyLow = low;
        setSalesPrice(price);
    }
    public Product getProduct() { return product; }
    public int getQtyTotal() { return qtyTotal; }
    public int getQtyReserved() { return qtyReserved; }
    public int getQtyAvailable() { return qtyTotal - qtyReserved; }
    public int getQtyReorder() { return qtyReorder; }
    public int getQtyLow() { return qtyLow; }
    public BigDecimal getSalesPrice() { return salesPrice; }
    public void setSalesPrice(BigDecimal price) {
        if (price == null || price.signum() < 0) throw new IllegalArgumentException("Price must be nonnegative");
        salesPrice = price.setScale(2, RoundingMode.HALF_UP);
    }
    private static void requirePositive(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive");
    }
    public boolean reserveItem(int quantity) {
        requirePositive(quantity);
        if (quantity > getQtyAvailable()) return false;
        qtyReserved += quantity;
        return true;
    }
    public void releaseItem(int quantity) {
        requirePositive(quantity);
        if (quantity > qtyReserved) throw new IllegalArgumentException("Cannot release unreserved stock");
        qtyReserved -= quantity;
    }
    public void sellItem(int quantity) {
        requirePositive(quantity);
        if (quantity > qtyReserved) throw new IllegalArgumentException("Sale must be reserved first");
        qtyReserved -= quantity;
        qtyTotal -= quantity;
        if (qtyTotal <= qtyLow) placeInventoryOrder();
    }
    /** Model an inventory order as an immediate delivery of the configured reorder quantity. */
    public void placeInventoryOrder() { qtyTotal = Math.addExact(qtyTotal, qtyReorder); }
    @Override public String toString() {
        return "%s %-12s total=%d reserved=%d available=%d price=%s".formatted(
                product.sku(), product.name(), qtyTotal, qtyReserved, getQtyAvailable(), salesPrice);
    }
}
