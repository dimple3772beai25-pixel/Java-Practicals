package practicals;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

/** Labs 47-49: Transfer money as one transaction and handle SQL exceptions. */
public class P16_TransactionAndSqlException {
    private static void createAccounts(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS BankAccount (account_id INT PRIMARY KEY, holder VARCHAR(60), balance DECIMAL(12,2) NOT NULL)");
            statement.executeUpdate("INSERT INTO BankAccount(account_id,holder,balance) VALUES (1,'Aarav',5000.00),(2,'Riya',2500.00) ON DUPLICATE KEY UPDATE holder=VALUES(holder)");
        }
    }

    public static void main(String[] args) {
        try (Connection connection = DbConnection.open()) {
            createAccounts(connection);
            connection.setAutoCommit(false);
            try (PreparedStatement debit = connection.prepareStatement("UPDATE BankAccount SET balance=balance-? WHERE account_id=? AND balance>=?");
                 PreparedStatement credit = connection.prepareStatement("UPDATE BankAccount SET balance=balance+? WHERE account_id=?")) {
                double amount = 500.00;
                debit.setDouble(1, amount); debit.setInt(2, 1); debit.setDouble(3, amount);
                int debited = debit.executeUpdate();
                if (debited != 1) throw new SQLException("Source account is missing or has insufficient funds.");
                credit.setDouble(1, amount); credit.setInt(2, 2);
                if (credit.executeUpdate() != 1) throw new SQLException("Destination account was not found.");
                connection.commit();
                System.out.println("Transfer completed. Transaction committed.");
            } catch (SQLException exception) {
                connection.rollback();
                System.err.println("Transfer failed; changes rolled back.");
                System.err.println("SQLState: " + exception.getSQLState() + " | Error code: " + exception.getErrorCode());
                System.err.println("Reason: " + exception.getMessage());
            } finally {
                connection.setAutoCommit(true);
            }
        } catch (SQLException exception) {
            System.err.println("Database error [SQLState=" + exception.getSQLState() + "]: " + exception.getMessage());
        }
    }
}
