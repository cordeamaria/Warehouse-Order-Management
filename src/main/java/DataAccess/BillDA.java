package DataAccess;

import Model.Bill;
import Utils.ConnectionFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Bill operations.
 * Handles database operations specific to bills.
 */
public class BillDA {
    private static final String INSERT_BILL =
            "INSERT INTO Bill (orderId,clientName, productName, quantity, totalPrice) " +
                    "VALUES (?,?, ?, ?, ?)";

    private static final String SELECT_ALL = "SELECT * FROM Bill";

    /**
     * Inserts a new bill into the database.
     * @param bill The Bill object to insert
     * @return The inserted Bill object with generated ID
     */
    public Bill insertBill(Bill bill) {
        Bill insertedBill = null;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_BILL, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, bill.orderId());
            stmt.setString(2, bill.clientName());
            stmt.setString(3, bill.productName());
            stmt.setInt(4, bill.quantity());
            stmt.setDouble(5, bill.totalPrice());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    int generatedId = rs.getInt(1);
                    insertedBill = new Bill(
                            generatedId,
                            bill.orderId(),
                            bill.clientName(),
                            bill.productName(),
                            bill.quantity(),
                            bill.totalPrice()
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return insertedBill;
    }

    /**
     * Retrieves all bills from the database.
     * @return List of all Bill objects
     */
    public List<Bill> getAllBills() {
        List<Bill> bills = new ArrayList<>();

        try (Connection conn = ConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL)) {

            while (rs.next()) {
                bills.add(new Bill(
                        rs.getInt("id"),
                        rs.getInt("orderId"),
                        rs.getString("clientName"),
                        rs.getString("productName"),
                        rs.getInt("quantity"),
                        rs.getDouble("totalPrice")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return bills;
    }
}