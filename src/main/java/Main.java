import database.DatabaseConnection;
import java.sql.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println("      SMART EXPENSE TRACKER");
        System.out.println("==============================");

        try (Connection con = DatabaseConnection.getConnection()) {

            System.out.println("MySQL connection successful!");

            while (true) {

                System.out.println("\n========== MENU ==========");
                System.out.println("1. Add Expense");
                System.out.println("2. View All Expenses");
                System.out.println("3. View Total Expense");
                System.out.println("4. View Expense by Category");
                System.out.println("5. Delete Expense");
                System.out.println("6. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        addExpense(con);
                        break;

                    case 2:
                        viewExpenses(con);
                        break;

                    case 3:
                        viewTotal(con);
                        break;

                    case 4:
                        viewByCategory(con);
                        break;

                    case 5:
                        deleteExpense(con);
                        break;

                    case 6:
                        System.out.println("Thank you for using Smart Expense Tracker!");
                        return;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }

        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }

    // 1. Add Expense
    static void addExpense(Connection con) throws SQLException {

        System.out.print("Enter description: ");
        String description = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        String sql = "INSERT INTO expenses " +
                     "(description, amount, category, expense_date) " +
                     "VALUES (?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, description);
        ps.setDouble(2, amount);
        ps.setString(3, category);
        ps.setDate(4, Date.valueOf(date));

        ps.executeUpdate();

        System.out.println("Expense added successfully! ✅");

        ps.close();
    }

    // 2. View All Expenses
    static void viewExpenses(Connection con) throws SQLException {

        String sql = "SELECT * FROM expenses";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n========== ALL EXPENSES ==========");

        while (rs.next()) {

            System.out.printf("ID: %d | Description: %s | Amount: Rs.%.2f | Category: %s | Date: %s%n",
                rs.getInt("id"),
                rs.getString("description"),
                rs.getDouble("amount"),
                rs.getString("category"),
                rs.getDate("expense_date"));
        }

        rs.close();
        st.close();
    }

    // 3. View Total Expense
    static void viewTotal(Connection con) throws SQLException {

        String sql = "SELECT SUM(amount) AS total_expense FROM expenses";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            double total = rs.getDouble("total_expense");
            System.out.printf("Total Expense: Rs.%.2f%n", total);
            
        }

        rs.close();
        st.close();
    }

    // 4. View Expense by Category
    static void viewByCategory(Connection con) throws SQLException {

        String sql = "SELECT category, SUM(amount) AS total " +
                     "FROM expenses GROUP BY category";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        System.out.println("\n====== EXPENSE BY CATEGORY ======");

        while (rs.next()) {

            String category = rs.getString("category");
            double total = rs.getDouble("total");

            System.out.printf("%s : Rs.%.2f%n", category, total);
        }

        rs.close();
        st.close();
    }

    // 5. Delete Expense
    static void deleteExpense(Connection con) throws SQLException {

        System.out.print("Enter Expense ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM expenses WHERE id = ?";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Expense deleted successfully! ✅");
        } else {
            System.out.println("Expense ID not found.");
        }

        ps.close();
    }
}