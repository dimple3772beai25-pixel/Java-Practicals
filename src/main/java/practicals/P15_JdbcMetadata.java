package practicals;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

/** Labs 43-46: Inspect result columns, database details, tables and table columns. */
public class P15_JdbcMetadata {
    public static void main(String[] args) {
        try (Connection connection = DbConnection.open(); Statement statement = connection.createStatement()) {
            try (ResultSet rows = statement.executeQuery("SELECT * FROM Student")) {
                ResultSetMetaData resultMeta = rows.getMetaData();
                System.out.println("Result-set column details:");
                for (int i = 1; i <= resultMeta.getColumnCount(); i++) {
                    System.out.printf("%s | type=%s | nullable=%s%n", resultMeta.getColumnName(i),
                            resultMeta.getColumnTypeName(i), resultMeta.isNullable(i));
                }
            }
            DatabaseMetaData databaseMeta = connection.getMetaData();
            System.out.println("\nDatabase: " + databaseMeta.getDatabaseProductName() + " " + databaseMeta.getDatabaseProductVersion());
            System.out.println("Driver: " + databaseMeta.getDriverName() + " " + databaseMeta.getDriverVersion());
            System.out.println("\nTables in current database:");
            try (ResultSet tables = databaseMeta.getTables(connection.getCatalog(), null, "%", new String[]{"TABLE"})) {
                while (tables.next()) System.out.println(tables.getString("TABLE_NAME"));
            }
            System.out.println("\nStudent table columns:");
            try (ResultSet columns = databaseMeta.getColumns(connection.getCatalog(), null, "Student", "%")) {
                while (columns.next()) System.out.println(columns.getString("COLUMN_NAME") + " : " + columns.getString("TYPE_NAME"));
            }
        } catch (Exception exception) {
            System.err.println("Metadata practical failed: " + exception.getMessage());
        }
    }
}
