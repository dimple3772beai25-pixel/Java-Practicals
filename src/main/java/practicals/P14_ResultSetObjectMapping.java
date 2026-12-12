package practicals;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/** Labs 40-42: Read ResultSet values and map each row to a Java object. */
public class P14_ResultSetObjectMapping {
    record Student(int id, String name, String course, double marks) { }

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT id, name, course, marks FROM Student ORDER BY id";
        try (Connection connection = DbConnection.open(); PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                students.add(new Student(rs.getInt("id"), rs.getString("name"),
                        rs.getString("course"), rs.getDouble("marks")));
            }
            System.out.println("Student objects created from database rows:");
            students.forEach(System.out::println);
        } catch (Exception exception) {
            System.err.println("Could not map ResultSet: " + exception.getMessage());
        }
    }
}
