package collections.inventory;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public final class ProductData {
    private ProductData() { }
    /** Read the supplied Java-constructor-shaped text as data, without executing it. */
    public static List<Product> load(Path file) throws IOException {
        Pattern pattern = Pattern.compile("new Product\\(\"([^\"]+)\",\"([^\"]+)\",\"([^\"]+)\",Category\\.(\\w+)\\),?");
        List<Product> products = new ArrayList<>();
        for (String line : Files.readAllLines(file)) {
            if (line.isBlank()) continue;
            Matcher match = pattern.matcher(line.strip());
            if (!match.matches()) throw new IllegalArgumentException("Invalid product: " + line);
            products.add(new Product(match.group(1), match.group(2), match.group(3), Category.valueOf(match.group(4))));
        }
        return products;
    }
}
