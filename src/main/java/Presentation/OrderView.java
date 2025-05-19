package Presentation;

import BusinessLogic.ClientBL;
import BusinessLogic.ProductBL;
import BusinessLogic.OrdersBL;
import Model.Bill;
import Model.Client;
import Model.Orders;
import Model.Product;

import javax.swing.*;
import java.awt.*;
import java.util.List;
/**
 * GUI for managing orders.
 * Provides a user interface for creating orders and viewing bills.
 */
public class OrderView extends JFrame {

    private JComboBox<Client> clientComboBox;
    private JComboBox<Product> productComboBox;
    private JTextField tfQuantity;
    private JButton btnCreateOrder, btnRefresh;

    private ClientBL clientBL;
    private ProductBL productBL;
    private OrdersBL ordersBL;
    /**
     * Constructs the OrderView and initializes the UI.
     */
    public OrderView() {
        super("Order Manager");

        clientBL = new ClientBL();
        productBL = new ProductBL();
        ordersBL = new OrdersBL();

        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        formPanel.add(new JLabel("Select Client:"));
        clientComboBox = new JComboBox<>();
        loadClients();
        formPanel.add(clientComboBox);

        formPanel.add(new JLabel("Select Product:"));
        productComboBox = new JComboBox<>();
        loadProducts();
        formPanel.add(productComboBox);

        formPanel.add(new JLabel("Quantity:"));
        tfQuantity = new JTextField();
        formPanel.add(tfQuantity);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnCreateOrder = new JButton("Create Order");
        btnRefresh = new JButton("Refresh");

        buttonPanel.add(btnCreateOrder);
        buttonPanel.add(btnRefresh);

        add(buttonPanel, BorderLayout.SOUTH);

        btnCreateOrder.addActionListener(e -> createOrder());
        btnRefresh.addActionListener(e -> refreshData());

        setVisible(true);
    }
    /**
     * Loads clients into the combo box.
     */
    private void loadClients() {
        List<Client> clients = clientBL.getAllClients();
        clientComboBox.removeAllItems();
        for (Client client : clients) {
            clientComboBox.addItem(client);
        }
    }
    /**
     * Loads products into the combo box.
     */
    private void loadProducts() {
        List<Product> products = productBL.getAllProducts();
        productComboBox.removeAllItems();
        for (Product product : products) {
            productComboBox.addItem(product);
        }
    }
    /**
     * Refreshes all data in the view.
     */
    private void refreshData() {
        loadClients();
        loadProducts();
        tfQuantity.setText("");
    }
    /**
     * Creates a new order and generates a bill.
     */
    private void createOrder() {
        try {
            Client selectedClient = (Client) clientComboBox.getSelectedItem();
            Product selectedProduct = (Product) productComboBox.getSelectedItem();
            int quantity = Integer.parseInt(tfQuantity.getText());

            Orders newOrder = new Orders(selectedClient.getId(), selectedProduct.getId(), quantity);
            Bill bill = ordersBL.addOrderWithBill(newOrder);
            refreshData();

            int option = JOptionPane.showOptionDialog(
                    this,
                    "Factură creată:\nClient: " + bill.clientName() +
                            "\nProduct: " + bill.productName() +
                            "\nQuantity: " + bill.quantity() +
                            "\nTotal Price: " + bill.totalPrice(),
                    "Factură creată",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    new String[]{"Descarcă PDF", "OK"},
                    "OK"
            );

            if (option == 0) {
                Utils.PDF.generateBillPDF(bill);
                JOptionPane.showMessageDialog(this, "PDF descărcat cu succes.");
            }


            refreshData();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Cantitate invalidă", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException | IllegalStateException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}