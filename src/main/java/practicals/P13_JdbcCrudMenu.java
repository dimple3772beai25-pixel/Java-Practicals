package practicals;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

/** Labs 37-39: Menu-driven Student CRUD using parameterized SQL. */
public class P13_JdbcCrudMenu {
    public static void main(String[] args) {
        try (Connection connection = DbConnection.open(); Scanner input = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\n1. Add  2. View all  3. Update marks  4. Delete  0. Exit");
                System.out.print("Choose: ");
                int choice = Integer.parseInt(input.nextLine());
                switch (choice) {
                    case 1 -> {
                        System.out.print("Id: "); int id = Integer.parseInt(input.nextLine());
                        System.out.print("Name: "); String name = input.nextLine();
                        System.out.print("Course: "); String course = input.nextLine();
                        System.out.print("Marks: "); double marks = Double.parseDouble(input.nextLine());
                        try (PreparedStatement ps = connection.prepareStatement("INSERT INTO Student(id,name,course,marks) VALUES(?,?,?,?)")) {
                            ps.setInt(1,id); ps.setString(2,name); ps.setString(3,course); ps.setDouble(4,marks);
                            System.out.println("Added rows: " + ps.executeUpdate());
                        }
                    }
                    case 2 -> {
                        try (PreparedStatement ps = connection.prepareStatement("SELECT id,name,course,marks FROM Student"); ResultSet rs = ps.executeQuery()) {
                            while (rs.next()) System.out.printf("%d | %s | %s | %.1f%n", rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4));
                        }
                    }
                    case 3 -> {
                        System.out.print("Id: "); int id = Integer.parseInt(input.nextLine());
                        System.out.print("New marks: "); double marks = Double.parseDouble(input.nextLine());
                        try (PreparedStatement ps = connection.prepareStatement("UPDATE Student SET marks=? WHERE id=?")) {
                            ps.setDouble(1,marks); ps.setInt(2,id); System.out.println("Updated rows: " + ps.executeUpdate());
                        }
                    }
                    case 4 -> {
                        System.out.print("Id to delete: "); int id = Integer.parseInt(input.nextLine());
                        try (PreparedStatement ps = connection.prepareStatement("DELETE FROM Student WHERE id=?")) {
                            ps.setInt(1,id); System.out.println("Deleted rows: " + ps.executeUpdate());
                        }
                    }
                    case 0 -> running = false;
                    default -> System.out.println("Please choose 0, 1, 2, 3 or 4.");
                }
            }
        } catch (Exception exception) {
            System.err.println("CRUD menu stopped: " + exception.getMessage());
        }
    }
}
