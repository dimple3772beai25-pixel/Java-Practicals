package practicals;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

/** Labs 31-33: Use executeUpdate() for INSERT/UPDATE/DELETE and executeQuery() for SELECT. */
public class P11_JdbcExecuteQueryUpdate {
    public static void main(String[] args) {
        try (Connection connection = DbConnection.open(); Statement statement = connection.createStatement();
             Scanner input = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\n1. Insert  2. Update marks  3. Delete  4. Display all  0. Exit");
                System.out.print("Choose an operation: ");
                int choice = Integer.parseInt(input.nextLine());
                switch (choice) {
                    case 1 -> {
                        System.out.print("Id: "); int id = Integer.parseInt(input.nextLine());
                        System.out.print("Name: "); String name = input.nextLine().replace("'", "''");
                        System.out.print("Course: "); String course = input.nextLine().replace("'", "''");
                        System.out.print("Marks: "); double marks = Double.parseDouble(input.nextLine());
                        String sql = "INSERT INTO Student(id,name,course,marks) VALUES(" + id + ",'" + name + "','" + course + "'," + marks + ")";
                        System.out.println("Rows inserted: " + statement.executeUpdate(sql));
                    }
                    case 2 -> {
                        System.out.print("Student id: "); int id = Integer.parseInt(input.nextLine());
                        System.out.print("New marks: "); double marks = Double.parseDouble(input.nextLine());
                        System.out.println("Rows updated: " + statement.executeUpdate("UPDATE Student SET marks=" + marks + " WHERE id=" + id));
                    }
                    case 3 -> {
                        System.out.print("Student id to delete: "); int id = Integer.parseInt(input.nextLine());
                        System.out.println("Rows deleted: " + statement.executeUpdate("DELETE FROM Student WHERE id=" + id));
                    }
                    case 4 -> {
                        try (ResultSet result = statement.executeQuery("SELECT id,name,course,marks FROM Student ORDER BY id")) {
                            while (result.next()) System.out.printf("%d | %s | %s | %.1f%n", result.getInt("id"),
                                    result.getString("name"), result.getString("course"), result.getDouble("marks"));
                        }
                    }
                    case 0 -> running = false;
                    default -> System.out.println("Please choose 0, 1, 2, 3 or 4.");
                }
            }
        } catch (Exception exception) {
            System.err.println("JDBC operation stopped. Check the input and database: " + exception.getMessage());
        }
    }
}
