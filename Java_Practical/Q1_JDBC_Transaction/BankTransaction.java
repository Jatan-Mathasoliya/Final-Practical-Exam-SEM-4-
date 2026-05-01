import java.sql.*;
import java.util.Properties;
import java.util.Scanner;
import java.io.FileInputStream;

// Simple student-style JDBC transaction example
public class BankTransaction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter account number to debit: ");
        int fromAccount = scanner.nextInt();
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream("db.properties")) {
            props.load(fis);
        } catch (Exception e) {
            System.out.println("Could not load db.properties: " + e.getMessage());
            return;
        }

        String url = props.getProperty("url");
        String user = props.getProperty("user");
        String pass = props.getProperty("password");

        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, user, pass);
            // turn off auto-commit for manual transaction control
            conn.setAutoCommit(false);

            // check balance of fromAccount
            PreparedStatement psCheck = conn.prepareStatement(
                    "SELECT balance FROM accounts WHERE account_number = ?");
            psCheck.setInt(1, fromAccount);
            ResultSet rs = psCheck.executeQuery();
            if (!rs.next()) {
                System.out.println("Account not found");
                conn.rollback();
                return;
            }

            double balance = rs.getDouble("balance");
            if (balance < amount) {
                // not enough balance -> rollback
                conn.rollback();
                System.out.println("Transaction Failed");
                return;
            }

            // debit from the given account
            PreparedStatement psDebit = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance - ? WHERE account_number = ?");
            psDebit.setDouble(1, amount);
            psDebit.setInt(2, fromAccount);
            psDebit.executeUpdate();

            // credit to account 102
            PreparedStatement psCredit = conn.prepareStatement(
                    "UPDATE accounts SET balance = balance + ? WHERE account_number = ?");
            psCredit.setDouble(1, amount);
            psCredit.setInt(2, 102);
            int rows = psCredit.executeUpdate();

            if (rows == 0) {
                // destination account missing -> rollback
                conn.rollback();
                System.out.println("Transaction Failed");
                return;
            }

            // everything ok -> commit
            conn.commit();
            System.out.println("Transaction Successful");

        } catch (Exception e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                // ignore
            }
            System.out.println("Transaction Failed");
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                // ignore
            }
        }
    }
}
