package Presentation;

import BusinessLogic.ClientBL;
import Model.Client;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * GUI for managing clients.
 * Provides a user interface for CRUD operations on clients.
 */
public class ClientView extends JFrame {
    private JTable clientTable;
    private JTextField tfName, tfAddress, tfEmail;
    private JButton btnAdd, btnUpdate, btnDelete, btnRefresh;

    private ClientBL clientService;
    private int updateId = -1;

    /**
     * Constructs the ClientView and initializes the UI.
     */
    public ClientView() {
        super("Client Manager");
        clientService = new ClientBL();

        setSize(900, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        clientTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(clientTable);
        add(scrollPane, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(2, 3, 10, 5));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        formPanel.add(new JLabel("Nume:"));
        formPanel.add(new JLabel("Adresa:"));
        formPanel.add(new JLabel("Email:"));

        tfName = new JTextField();
        tfAddress = new JTextField();
        tfEmail = new JTextField();

        formPanel.add(tfName);
        formPanel.add(tfAddress);
        formPanel.add(tfEmail);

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

        setupButtonActions();
        refreshTable();

        setVisible(true);
    }


    private void setupButtonActions() {
        btnAdd.addActionListener(e -> Add());
        btnUpdate.addActionListener(e -> Update());
        btnDelete.addActionListener(e -> Delete());
        btnRefresh.addActionListener(e -> refreshTable());
    }


    private void Add() {
        try {
            Client c = new Client(tfName.getText(), tfAddress.getText(), tfEmail.getText());
            clientService.addClient(c);
            clearFields();
            refreshTable();
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    private void Update() {
        if (updateId == -1) {
            String input = JOptionPane.showInputDialog(this, "Introdu ID-ul clientului pentru actualizare:");
            if (input == null || input.isEmpty()) return;
            try {
                int id = Integer.parseInt(input);
                Client existing = clientService.getClientById(id);
                if (existing != null) {
                    tfName.setText(existing.getName());
                    tfAddress.setText(existing.getAddress());
                    tfEmail.setText(existing.getEmail());
                    updateId = id;
                    JOptionPane.showMessageDialog(this, "Modifică datele și apasă din nou pe Update.");
                } else {
                    JOptionPane.showMessageDialog(this, "Clientul nu există.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID invalid.");
            }
        } else {
            Client updated = new Client(updateId, tfName.getText(), tfAddress.getText(), tfEmail.getText());
            clientService.updateClient(updated);
            JOptionPane.showMessageDialog(this, "Client actualizat!");
            updateId = -1;
            clearFields();
            refreshTable();
        }
    }


    private void Delete() {
        String input = JOptionPane.showInputDialog(this, "Introdu ID-ul clientului de șters:");
        if (input == null || input.isEmpty()) return;
        try {
            int id = Integer.parseInt(input);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Ești sigur că vrei să ștergi clientul cu ID: " + id + "?");
            if (confirm == JOptionPane.YES_OPTION) {
                clientService.deleteClient(id);
                refreshTable();
                clearFields();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID invalid.");
        }
    }

    /**
     * Refreshes the client table with current data.
     */
    private void refreshTable() {
        List<Client> clients = clientService.getAllClients();
        JTable newTable = Table.createTable(clients); // presupune reflecție
        clientTable.setModel(newTable.getModel());
    }

    /**
     * Clears all input fields.
     */
    private void clearFields() {
        tfName.setText("");
        tfAddress.setText("");
        tfEmail.setText("");
    }
}
