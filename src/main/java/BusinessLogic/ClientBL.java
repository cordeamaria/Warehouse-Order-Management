package BusinessLogic;

import DataAccess.ClientDA;
import Model.Client;

import java.util.List;

/**
 * Business Logic Layer for Client operations.
 * Handles client-related business rules and gives data access to ClientDA.
 */
public class ClientBL {
    private final ClientDA clientDAO = new ClientDA();

    /**
     * Gets all clients from the database.
     * @return List of all Client objects
     */
    public List<Client> getAllClients() {
        return clientDAO.findAll();
    }

    /**
     * Find a client by their ID.
     * @param id The ID of the client to find
     * @return The Client object, or null if not found
     */
    public Client getClientById(int id) {
        return clientDAO.findById(id);
    }

    /**
     * Adds a new client to the database.
     * @param c The Client object to add
     * @throws IllegalArgumentException if name or email is empty
     */
    public void addClient(Client c) {
        if (c.getName().isEmpty() || c.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Name and Email cannot be empty.");
        }
        clientDAO.insert(c);
    }

    /**
     * Updates an existing client in the database.
     * @param c The Client object with updated information
     */
    public void updateClient(Client c) {
        clientDAO.update(c);
    }

    /**
     * Deletes a client from the database.
     * @param id The ID of the client to delete
     */
    public void deleteClient(int id) {
        clientDAO.delete(id);
    }
}