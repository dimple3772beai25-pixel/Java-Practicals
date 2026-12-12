package practicals;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/** Labs 28-30: Connect to MySQL, create Student table, insert and select rows. */
public class P10_JdbcBasicStatement {
    public static void main(String[] args) {
        String createTable = "CREATE TABLE IF NOT EXISTS Student (id INT PRIMARY KEY, name VARCHAR(60), course VARCHAR(40), marks DOUBLE)";
        String insert = "INSERT INTO Student (id, name, course, marks) VALUES (1001, 'Aarav', 'CSE', 87.5) ON DUPLICATE KEY UPDATE name=VALUES(name), course=VALUES(course), marks=VALUES(marks)";
        try (Connection connection = DbConnection.open(); Statement statement = connection.createStatement()) {
            statement.executeUpdate(createTable);
            statement.executeUpdate(insert);
            try (ResultSet result = statement.executeQuery("SELECT id, name, course, marks FROM Student")) {
                while (result.next()) {
                    System.out.printf("%d | %s | %s | %.1f%n", result.getInt("id"),
                            result.getString("name"), result.getString("course"), result.getDouble("marks"));
                }
            }
        } catch (Exception exception) {
            System.err.println("JDBC practical could not complete: " + exception.getMessage());
        }
    }
}
