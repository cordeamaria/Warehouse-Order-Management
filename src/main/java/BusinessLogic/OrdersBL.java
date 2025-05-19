package BusinessLogic;

import DataAccess.OrdersDA;
import DataAccess.BillDA;
import DataAccess.ClientDA;
import DataAccess.ProductDA;
import Model.Orders;
import Model.Bill;
import Model.Client;
import Model.Product;

import java.util.List;

/**
 * Business Logic Layer for Order operations.
 * Handles order processing, stock validation, and bill generation.
 */
public class OrdersBL {
    private final OrdersDA ordersDAO = new OrdersDA();
    private final ClientDA clientDAO = new ClientDA();
    private final ProductDA productDAO = new ProductDA();
    private final BillDA billDAO = new BillDA();

    /**
     * Gets all orders from the database.
     * @return List of all Orders objects
     */
    public List<Orders> getAllOrders() {
        return ordersDAO.findAll();
    }

    /**
     * Gets an order by its ID.
     * @param id The ID of the order to retrieve
     * @return The Orders object, or null if not found
     */
    public Orders getOrderById(int id) {
        return ordersDAO.findById(id);
    }

    /**
     * Creates a new order with an associated bill.
     * @param order The order to create
     * @return The generated Bill object
     * @throws IllegalArgumentException if stock is insufficient or client/product is invalid
     * @throws IllegalStateException if order creation fails
     */
    public Bill addOrderWithBill(Orders order) {
        if (!hasEnoughStock(order.getProduct_id(), order.getQuantity())) {
            throw new IllegalArgumentException("Not enough stock for this order.");
        }

        Client client = clientDAO.findById(order.getClient_id());
        Product product = productDAO.findById(order.getProduct_id());

        if (client == null || product == null) {
            throw new IllegalArgumentException("Invalid client or product");
        }

        int orderId = ordersDAO.insertAndReturnId(order);
        if (orderId == -1) {
            throw new IllegalStateException("Failed to create order");
        }

        ordersDAO.decreaseStock(order.getProduct_id(), order.getQuantity());

        double totalPrice = product.getPrice() * order.getQuantity();
        Bill bill = new Bill(
                0,
                orderId,
                client.getName(),
                product.getName(),
                order.getQuantity(),
                totalPrice
        );

        bill= billDAO.insertBill(bill);
        return bill;
    }

    /**
     * Updates an existing order in the database.
     * @param order The Orders object with updated information
     */
    public void updateOrder(Orders order) {
        ordersDAO.update(order);
    }

    /**
     * Deletes an order from the database.
     * @param id The ID of the order to delete
     */
    public void deleteOrder(int id) {
        ordersDAO.delete(id);
    }

    /**
     * Retrieves all bills from the database.
     * @return List of all Bill objects
     */
    public List<Bill> getAllBills() {
        return billDAO.getAllBills();
    }

    /**
     * Checks if there is sufficient stock for a product.
     * @param productId The ID of the product to check
     * @param quantity The desired quantity
     * @return true if stock is sufficient, false otherwise
     */
    public boolean hasEnoughStock(int productId, int quantity) {
        return ordersDAO.hasEnoughStock(productId, quantity);
    }

}