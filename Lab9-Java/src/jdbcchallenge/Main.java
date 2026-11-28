package jdbcchallenge;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/lab9";
        String user = "root";
        String password = ""; // Enter your MySQL password here.

        try (Scanner input = new Scanner(System.in)) {
            System.out.println("1. Insert an order");
            System.out.println("2. Delete an order");
            int choice = input.nextInt();
            if (choice != 1 && choice != 2) {
                System.out.println("Invalid choice.");
                return;
            }

            try (Connection connection = DriverManager.getConnection(url, user, password)) {
                connection.setAutoCommit(false);

                try (Statement statement = connection.createStatement()) {
                    if (choice == 1) {
                        String date = LocalDateTime.now().format(
                                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

                        statement.executeUpdate("INSERT INTO orders (customer_name, created_at) "
                                + "VALUES ('Lab 9 Customer', '" + date + "')",
                                Statement.RETURN_GENERATED_KEYS);

                        long orderId;
                        try (ResultSet keys = statement.getGeneratedKeys()) {
                            keys.next();
                            orderId = keys.getLong(1);
                        }

                        statement.executeUpdate("INSERT INTO order_details "
                                + "(order_id, product_name, quantity, unit_price) VALUES "
                                + "(" + orderId + ", 'Notebook', 2, 25.00), "
                                + "(" + orderId + ", 'Pen', 3, 5.50)");

                        connection.commit();
                        System.out.println("Order " + orderId + " inserted with two details.");
                    } else {
                        System.out.print("Order ID to delete: ");
                        long orderId = input.nextLong();

                        // Delete the details before the order because of the foreign key.
                        statement.executeUpdate("DELETE FROM order_details WHERE order_id = " + orderId);
                        int deleted = statement.executeUpdate("DELETE FROM orders WHERE order_id = " + orderId);

                        connection.commit();
                        System.out.println(deleted == 1 ? "Order and details deleted." : "Order not found.");
                    }
                } catch (SQLException e) {
                    connection.rollback();
                    System.out.println("Transaction cancelled.");
                    throw e;
                }
            }
        }
    }
}
