package Presentation;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.lang.reflect.Field;
import java.util.List;
/**
 * Utility class for dynamically creating JTables from lists of objects using reflection.
 * Automatically extracts field names and values to populate table columns and rows.
 */
public class Table {
    /**
     * Creates a JTable from a list of objects by inspecting their fields via reflection.
     *
     * @param list The list of objects to display in the table
     * @return A JTable populated with the object data
     * @throws SecurityException if reflection access to fields is denied
     */
    public static JTable createTable(List<?> list) {
        if (list == null || list.isEmpty()) return new JTable();

        Object firstObj = list.get(0);
        Field[] fields = firstObj.getClass().getDeclaredFields();

        String[] columnNames = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            columnNames[i] = fields[i].getName();
        }

        Object[][] data = new Object[list.size()][fields.length];
        try {
            for (int i = 0; i < list.size(); i++) {
                Object obj = list.get(i);
                for (int j = 0; j < fields.length; j++) {
                    fields[j].setAccessible(true);
                    data[i][j] = fields[j].get(obj);
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }

        return new JTable(new DefaultTableModel(data, columnNames));
    }
}

