package collections.inventory;

import java.util.Objects;

/** Manufacturer data is immutable; the SKU identifies the product. */
public record Product(String sku, String name, String manufacturer, Category category) {
    public Product {
        if (sku == null || sku.isBlank() || name == null || name.isBlank()
                || manufacturer == null || manufacturer.isBlank() || category == null)
            throw new IllegalArgumentException("Product fields are required");
    }
    @Override public boolean equals(Object other) {
        return other instanceof Product product && sku.equals(product.sku);
    }
    @Override public int hashCode() { return Objects.hash(sku); }
}
