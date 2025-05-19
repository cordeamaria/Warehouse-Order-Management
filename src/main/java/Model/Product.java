package Model;

/**
 * Represents a product in the system.
 */
public class Product {
    private int id;
    private String name;
    private int stock;
    private double price;

    /**
     * Constructs a product with all fields.
     *
     * @param id    The product ID
     * @param name  The product name
     * @param stock The product stock
     * @param price The product price
     */
    public Product(int id, String name, int stock, double price) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.price = price;
    }

    /**
     * Constructs a product without ID (for new products).
     *
     * @param name  The product name
     * @param stock The product stock
     * @param price The product price
     */
    public Product(String name, int stock, double price) {
        this.name = name;
        this.stock = stock;
        this.price = price;
    }

    /**
     * Default constructor.
     */
    public Product() {
    }


    /**
     * Gets the product ID.
     *
     * @return The product ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the product ID.
     *
     * @param id The new product ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the product name.
     *
     * @return The product name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the product name.
     *
     * @param name The new product name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the product stock.
     *
     * @return The product stock
     */
    public int getStock() {
        return stock;
    }

    /**
     * Sets the product stock.
     *
     * @param stock The new product stock
     */
    public void setStock(int stock) {
        this.stock = stock;
    }

    /**
     * Gets the product price.
     *
     * @return The product price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the product price.
     *
     * @param price The new product price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Returns a string representation of the product (just the name).
     *
     * @return The product name
     */
    @Override
    public String toString() {
        return name;
    }



}