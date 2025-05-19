package Presentation;

import BusinessLogic.ProductBL;
import Model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.List;
/**
 * GUI for managing products.
 * Provides a user interface for CRUD operations on products.
 */
public class ProductView extends JFrame {
    private JTable productTable;
    private JTextField tfName, tfStock, tfPrice;
    private JButton btnAdd, btnUpdate, btnDelete, btnRefresh;
    private int updateId = -1;

    private ProductBL productBL;
    /**
     * Constructs the ProductView and initializes the UI.
     */
    public ProductView() {
        super("Product Manager");
        productBL = new ProductBL();

        setSize(900, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        productTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(productTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(2, 3, 10, 5)); // 2 rânduri, 3 coloane
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Nume:"));
        formPanel.add(new JLabel("Stock:"));
        formPanel.add(new JLabel("Preț:"));

        tfName = new JTextField();
        tfStock = new JTextField();
        tfPrice = new JTextField();

        formPanel.add(tfName);
        formPanel.add(tfStock);
        formPanel.add(tfPrice);

        add(formPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnRefresh = new JButton("Refresh");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnRefresh);

        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();

        btnAdd.addActionListener(e -> {
            try {
                String name = tfName.getText();
                int stock = Integer.parseInt(tfStock.getText());
                double price = Double.parseDouble(tfPrice.getText());

                Product p = new Product(name, stock, price);
                productBL.addProduct(p);  // Use ProductBL for adding the product
                clearFields();
                refreshTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid data.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnUpdate.addActionListener(e -> {
            if (updateId == -1) {
                String input = JOptionPane.showInputDialog(this, "Introdu ID-ul produsului pentru actualizare:");
                if (input == null || input.isEmpty()) return;
                try {
                    int id = Integer.parseInt(input);
                    Product existing = productBL.getProductById(id);
                    if (existing != null) {
                        tfName.setText(existing.getName());
                        tfStock.setText(String.valueOf(existing.getStock()));
                        tfPrice.setText(String.valueOf(existing.getPrice()));
                        updateId = id;
                        JOptionPane.showMessageDialog(this, "Modifica datele si apasa din nou pe Update.");
                    } else {
                        JOptionPane.showMessageDialog(this, "Produsul nu exista.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "ID invalid.");
                }
            } else {
                try {
                    Product updatedProduct = new Product(updateId, tfName.getText(), Integer.parseInt(tfStock.getText()), Double.parseDouble(tfPrice.getText()));
                    productBL.updateProduct(updatedProduct);
                    JOptionPane.showMessageDialog(this, "Produsul a fost actualizat cu succes!");
                    clearFields();
                    refreshTable();
                    updateId = -1;
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Invalid data for update.", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnDelete.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Introdu ID-ul produsului pentru ștergere:");
            if (input == null || input.isEmpty()) return;
            try {
                int id = Integer.parseInt(input);
                productBL.deleteProduct(id);  // Use ProductBL for deleting the product
                JOptionPane.showMessageDialog(this, "Produsul a fost șters cu succes!");
                clearFields();
                refreshTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID invalid.");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnRefresh.addActionListener(e -> refreshTable());

        // Table row selection
        productTable.getSelectionModel().addListSelectionListener(e -> {
            int row = productTable.getSelectedRow();
            if (row >= 0) {
                tfName.setText(productTable.getValueAt(row, 1).toString());
                tfStock.setText(productTable.getValueAt(row, 2).toString());
                tfPrice.setText(productTable.getValueAt(row, 3).toString());
            }
        });

        setVisible(true);
    }
    /**
     * Refreshes the product table with current data.
     */
    private void refreshTable() {
        List<Product> products = productBL.getAllProducts();  // Use ProductBL for fetching all products
        JTable newTable = Table.createTable(products);
        productTable.setModel(newTable.getModel());
    }
    /**
     * Clears all input fields.
     */
    private void clearFields() {
        tfName.setText("");
        tfStock.setText("");
        tfPrice.setText("");
    }
}
