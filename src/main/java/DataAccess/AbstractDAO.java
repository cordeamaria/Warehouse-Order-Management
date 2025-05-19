package DataAccess;

import Utils.ConnectionFactory;

import java.lang.reflect.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Abstract Data Access Object that provides common CRUD operations for all entities.
 * @param <T> The type of entity this DAO handles
 */
public abstract class AbstractDAO<T> {
    private final Class<T> type;

    @SuppressWarnings("unchecked")
    /**
     * Constructs an AbstractDAO and determines the actual type parameter.
     */
    public AbstractDAO() {
        this.type = (Class<T>) ((ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
    }

    /**
     * Gets all entities from the database.
     * @return List of all entities
     */
    public List<T> findAll() {
        List<T> list = new ArrayList<>();
        String query = "SELECT * FROM " + type.getSimpleName();

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(createObject(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Gets an entity by its ID.
     * @param id The ID of the entity to retrieve
     * @return The entity object, or null if not found
     */
    public T findById(int id) {
        String query = "SELECT * FROM " + type.getSimpleName() + " WHERE id=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return createObject(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Inserts a new entity into the database.
     * @param obj The entity object to insert
     */
    public void insert(T obj) {
        Field[] fields = type.getDeclaredFields();
        StringBuilder query = new StringBuilder("INSERT INTO " + type.getSimpleName() + " (");
        StringBuilder placeholders = new StringBuilder(" VALUES (");

        for (int i = 1; i < fields.length; i++) {
            query.append(fields[i].getName());
            placeholders.append("?");
            if (i < fields.length - 1) {
                query.append(", ");
                placeholders.append(", ");
            }
        }
        query.append(")").append(placeholders).append(")");

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query.toString())) {
            for (int i = 1; i < fields.length; i++) {
                fields[i].setAccessible(true);
                stmt.setObject(i, fields[i].get(obj));
            }
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Updates an existing entity in the database.
     * @param obj The entity object with updated information
     */
    public void update(T obj) {
        Field[] fields = type.getDeclaredFields();
        StringBuilder query = new StringBuilder("UPDATE " + type.getSimpleName() + " SET ");

        for (int i = 1; i < fields.length; i++) {
            query.append(fields[i].getName()).append("=?");
            if (i < fields.length - 1) query.append(", ");
        }

        query.append(" WHERE id=?");

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement stmt = con.prepareStatement(query.toString())) {
            for (int i = 1; i < fields.length; i++) {
                fields[i].setAccessible(true);
                stmt.setObject(i, fields[i].get(obj));
            }
            fields[0].setAccessible(true);
            stmt.setObject(fields.length, fields[0].get(obj)); // id
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Deletes an entity from the database.
     * @param id The ID of the entity to delete
     */
    public void delete(int id) {
        String query = "DELETE FROM " + type.getSimpleName() + " WHERE id=?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Creates an object from a ResultSet.
     * @param rs The ResultSet containing the data
     * @return The created object
     * @throws Exception if object creation fails
     */
    private T createObject(ResultSet rs) throws Exception {
        T instance = type.getDeclaredConstructor().newInstance();
        for (Field field : type.getDeclaredFields()) {
            field.setAccessible(true);
            Object value = rs.getObject(field.getName());
            field.set(instance, value);
        }
        return instance;
    }
}