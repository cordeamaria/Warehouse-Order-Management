package BusinessLogic;

import DataAccess.ProductDA;
import Model.Product;

import java.util.List;

/**
 * Business Logic Layer for Product operations.
 * Handles product-related business rules and validation.
 */
public class ProductBL {
    private final ProductDA productDA = new ProductDA();

    /**
     * Gets all products from the database.
     * @return List of all Product objects
     */
    public List<Product> getAllProducts() {
        return productDA.findAll();
    }

    /**
     * Gets a product by its ID.
     * @param id The ID of the product to retrieve
     * @return The Product object, or null if not found
     */
    public Product getProductById(int id) {
        return productDA.findById(id);
    }

    /**
     * Adds a new product to the database.
     * @param p The Product object to add
     * @throws IllegalArgumentException if product data is invalid
     */
    public void addProduct(Product p) {
        if (p.getName().isEmpty() || p.getPrice() <= 0 || p.getStock() < 0) {
            throw new IllegalArgumentException("Invalid product data.");
        }
        productDA.insert(p);
    }

    /**
     * Updates an existing product in the database.
     * @param p The Product object with updated information
     */
    public void updateProduct(Product p) {
        productDA.update(p);
    }

    /**
     * Deletes a product from the database.
     * @param id The ID of the product to delete
     */
    public void deleteProduct(int id) {
        productDA.delete(id);
    }
}