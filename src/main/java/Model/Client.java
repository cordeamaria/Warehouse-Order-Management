package Model;

/**
 * Represents a client in the system.
 */
public class Client {
    private int id;
    private String name;
    private String address;
    private String email;

    /**
     * Default constructor.
     */
    public Client() {
    }

    /**
     * Constructs a client without ID (for new clients).
     * @param name The client's name
     * @param address The client's address
     * @param email The client's email
     */
    public Client(String name, String address, String email) {
        this.name = name;
        this.address = address;
        this.email = email;
    }

    /**
     * Constructs a client with all fields.
     * @param id The client's ID
     * @param name The client's name
     * @param address The client's address
     * @param email The client's email
     */
    public Client(int id, String name, String address, String email) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
    }

    /**
     * Gets the client's ID.
     * @return The client's ID
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the client's ID.
     * @param id The new ID
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Gets the client's name.
     * @return The client's name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the client's name.
     * @param name The new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the client's address.
     * @return The client's address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the client's address.
     * @param address The new address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the client's email.
     * @return The client's email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the client's email.
     * @param email The new email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Returns a string representation of the client.
     * @return String containing client details
     */
    @Override
    public String toString(){
        return("ID: "+id+" Name: " + name+ " Address: " + address+ " Email: " + email);
    }
}