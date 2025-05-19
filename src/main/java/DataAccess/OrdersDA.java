package DataAccess;

import Model.Orders;
import Utils.ConnectionFactory;

import java.sql.*;

/**
 * Data Access Object for Order operations.
 * Extends AbstractDAO and provides order-specific data access methods.
 */
public class OrdersDA extends AbstractDAO<Orders> {

    /**
     * Checks if there is sufficient stock for a product.
     * @param productId The ID of the product to check
     * @param quantity The desired quantity
     * @return true if stock is sufficient, false otherwise
     */
    public boolean hasEnoughStock(int productId, int quantity) {
        String sql = "SELECT stock FROM Product WHERE id = ?";
        int stock = 0;

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, productId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                stock = rs.getInt("stock");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stock >= quantity;
    }

    /**
     * Decreases the stock of a product.
     * @param productId The ID of the product
     * @param quantity The amount to decrease
     */
    public void decreaseStock(int productId, int quantity) {
        String sql = "UPDATE Product SET stock = stock - ? WHERE id = ? AND stock >= ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, quantity);
            stmt.setInt(2, productId);
            stmt.setInt(3, quantity);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Inserts a new order and returns its generated ID.
     * @param order The order to insert
     * @return The generated ID of the new order, or -1 if insertion failed
     */
    public int insertAndReturnId(Orders order) {
        String query = "INSERT INTO Orders (client_id, product_id, quantity) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, order.getClient_id());
            stmt.setInt(2, order.getProduct_id());
            stmt.setInt(3, order.getQuantity());

            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}