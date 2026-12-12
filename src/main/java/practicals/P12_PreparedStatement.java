package practicals;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

/** Labs 34-36: Insert, search and update Student records with PreparedStatement. */
public class P12_PreparedStatement {
    public static void main(String[] args) {
        String insertSql = "INSERT INTO Student (id, name, course, marks) VALUES (?, ?, ?, ?) ON DUPLICATE KEY UPDATE name=VALUES(name), course=VALUES(course), marks=VALUES(marks)";
        String searchSql = "SELECT id, name, course, marks FROM Student WHERE id = ?";
        String updateSql = "UPDATE Student SET marks = ? WHERE id = ?";
        try (Connection connection = DbConnection.open(); Scanner input = new Scanner(System.in)) {
            System.out.print("Student id: "); int id = Integer.parseInt(input.nextLine());
            System.out.print("Student name: "); String name = input.nextLine();
            System.out.print("Course: "); String course = input.nextLine();
            System.out.print("Marks: "); double marks = Double.parseDouble(input.nextLine());
            try (PreparedStatement insert = connection.prepareStatement(insertSql)) {
                insert.setInt(1, id); insert.setString(2, name); insert.setString(3, course); insert.setDouble(4, marks);
                System.out.println("Insert/update affected rows: " + insert.executeUpdate());
            }
            try (PreparedStatement search = connection.prepareStatement(searchSql)) {
                search.setInt(1, id);
                try (ResultSet result = search.executeQuery()) {
                    if (result.next()) System.out.println("Search result: " + result.getString("name") + ", marks=" + result.getDouble("marks"));
                }
            }
            try (PreparedStatement update = connection.prepareStatement(updateSql)) {
                update.setDouble(1, marks + 1); update.setInt(2, id);
                System.out.println("Updated rows: " + update.executeUpdate());
            }
        } catch (Exception exception) {
            System.err.println("PreparedStatement example failed: " + exception.getMessage());
        }
    }
}
