package exercise4;

import java.util.Locale;

public class Main {
    public static String applyManipulation(String input, StringManipulator manipulator) {
        return manipulator.manipulate(input);
    }
    public static void main(String[] args) {
        StringManipulator uppercase = input -> input.toUpperCase(Locale.ROOT);
        StringManipulator reverse = input -> new StringBuilder(input).reverse().toString();
        System.out.println(applyManipulation("Hello Java", uppercase));
        System.out.println(applyManipulation("Hello Java", reverse));
        System.out.println(applyManipulation("Lambda expressions", input -> input + "!"));
    }
}
