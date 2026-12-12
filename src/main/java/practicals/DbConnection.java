package practicals;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Shared connection helper. Credentials are read from environment variables. */
public final class DbConnection {
    private DbConnection() { }
    public static Connection open() throws SQLException {
        String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/java_practicals");
        String user = System.getenv().getOrDefault("DB_USER", "root");
        String password = System.getenv().getOrDefault("DB_PASSWORD", "");
        return DriverManager.getConnection(url, user, password);
    }
}
