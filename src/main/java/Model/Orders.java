package Model;

/**
 * Represents an order in the system.
 */
public class Orders {
    private int id;
    private int client_id;
    private int product_id;
    private int quantity;

    /**
     * Constructs an order without ID (for new orders).
     * @param client_id The ID of the client
     * @param product_id The ID of the product
     * @param quantity The quantity ordered
     */
    public Orders(int client_id, int product_id, int quantity) {
        this.client_id = client_id;
        this.product_id = product_id;
        this.quantity = quantity;
    }

    /**
     * Constructs an order with all fields.
     * @param id The order ID
     * @param client_id The ID of the client
     * @param product_id The ID of the product
     * @param quantity The quantity ordered
     */
    public Orders(int id, int client_id, int product_id, int quantity) {
        this.id = id;
        this.client_id = client_id;
        this.product_id = product_id;
        this.quantity = quantity;
    }

    /**
     * Default constructor.
     */
    public Orders() {
    }

    /**
     * Gets the order ID.
     * @return The order ID
     */
    public int getId() { return id; }

    /**
     * Gets the client ID.
     * @return The client ID
     */
    public int getClient_id() { return client_id; }

    /**
     * Gets the product ID.
     * @return The product ID
     */
    public int getProduct_id() { return product_id; }

    /**
     * Gets the quantity.
     * @return The quantity
     */
    public int getQuantity() { return quantity; }

    /**
     * Sets the order ID.
     * @param id The new order ID
     */
    public void setId(int id) { this.id = id; }

    /**
     * Sets the client ID.
     * @param client_id The new client ID
     */
    public void setClient_id(int client_id) { this.client_id = client_id; }

    /**
     * Sets the product ID.
     * @param product_id The new product ID
     */
    public void setProduct_id(int product_id) { this.product_id = product_id; }

    /**
     * Sets the quantity.
     * @param quantity The new quantity
     */
    public void setQuantity(int quantity) { this.quantity = quantity; }


    /**
     * Returns a string representation of the order.
     * @return String containing order details
     */
    @Override
    public String toString() {
        return "Order [id=" + id + ", clientId=" + client_id + ", productId=" + product_id + ", quantity=" + quantity + "]";
    }
}