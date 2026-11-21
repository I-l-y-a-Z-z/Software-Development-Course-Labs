package exercise3;

import java.util.*;
import java.util.function.*;

public class Main {
    public static String everySecondCharacter(Function<String, String> function, String source) {
        return function.apply(source);
    }
    public static void main(String[] args) {
        // Mini challenge 1: replace the anonymous Consumer with a lambda.
        Consumer<String> printTheParts = sentence -> {
            for (String part : sentence.split(" ")) System.out.println(part);
        };
        printTheParts.accept("Learning Java lambdas");
        // Mini challenges 2 and 3.
        UnaryOperator<String> everySecondChar = source -> {
            StringBuilder result = new StringBuilder();
            for (int i = 1; i < source.length(); i += 2) result.append(source.charAt(i));
            return result.toString();
        };
        System.out.println(everySecondChar.apply("1234567890"));
        // Mini challenges 4 and 5: execute through a method parameter.
        System.out.println(everySecondCharacter(everySecondChar, "1234567890"));
        // Mini challenges 6 and 7.
        Supplier<String> iLoveJava = () -> "I love Java";
        String supplierResult = iLoveJava.get();
        System.out.println(supplierResult);
        // Final challenge: Arrays.asList is a view backed by the original array.
        String[] names = {"aNNa", "Bob", "aLiCe", "dAvid", "cArol"};
        List<String> backedNames = Arrays.asList(names);
        backedNames.replaceAll(name -> name.toUpperCase(Locale.ROOT));
        backedNames.forEach(System.out::println);
        Random random = new Random(8);
        backedNames.replaceAll(name -> name + " " + (char) ('A' + random.nextInt(26)) + ".");
        backedNames.forEach(System.out::println);
        backedNames.replaceAll(name -> name + " " + new StringBuilder(name.split(" ")[0]).reverse());
        backedNames.forEach(System.out::println);
        List<String> nonPalindromes = new ArrayList<>(backedNames);
        nonPalindromes.removeIf(name -> {
            String[] parts = name.split(" ");
            return parts[0].equals(parts[parts.length - 1]);
        });
        System.out.println("After removing palindromes:");
        nonPalindromes.forEach(System.out::println);
    }
}
