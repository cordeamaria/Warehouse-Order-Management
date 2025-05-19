package Model;

/**
 * Represents a bill for an order.
 * @param id The unique identifier of the bill
 * @param orderId The ID of the associated order
 * @param clientName The name of the client
 * @param productName The name of the product
 * @param quantity The quantity of products ordered
 * @param totalPrice The total price of the order
 */
public record Bill(
        int id,
        int orderId,
        String clientName,
        String productName,
        int quantity,
        double totalPrice
){}