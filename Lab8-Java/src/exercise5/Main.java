package exercise5;

import java.util.*;
import java.util.function.Function;

public class Main {
    public static String addReversedLastName(String name) {
        return name + " " + new StringBuilder(name.split(" ")[0]).reverse();
    }
    public static void transformNames(String[] names, List<? extends Function<String, String>> operations) {
        for (Function<String, String> operation : operations) {
            Arrays.setAll(names, i -> names[i].transform(operation));
            Arrays.asList(names).forEach(System.out::println);
            System.out.println();
        }
    }
    public static void main(String[] args) {
        String[] names = {" aNNa ", "bOB", "aLiCe", "DaVid"};
        Random random = new Random(8);
        String prefix = "Student: ";
        List<Function<String, String>> operations = List.of(
                String::strip, // Unbound instance method reference.
                name -> name.toUpperCase(Locale.ROOT),
                name -> name + " " + (char) ('A' + random.nextInt(26)) + ".",
                Main::addReversedLastName, // Static method reference.
                name -> name.replace(".", "!"),
                prefix::concat, // Bound instance method reference.
                String::new); // Constructor reference.
        transformNames(names, operations);
    }
}
