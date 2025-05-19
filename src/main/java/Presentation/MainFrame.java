package Presentation;

import javax.swing.*;
import java.awt.*;
/**
 * Main application frame that manages navigation between different views.
 */
public class MainFrame extends JFrame {
    private JPanel mainPanel;
    private CardLayout cardLayout;
    /**
     * Constructs the MainFrame and initializes the UI.
     */
    public MainFrame() {
        super("Business Management System");
        setSize(1000, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        JPanel clientWrapper = createView(new ClientView());
        JPanel productWrapper = createView(new ProductView());
        JPanel orderWrapper = createView(new OrderView());

        mainPanel.add(clientWrapper, "Client");
        mainPanel.add(productWrapper, "Product");
        mainPanel.add(orderWrapper, "Order");

        JButton btnClient = new JButton("Client Management");
        JButton btnProduct = new JButton("Product Management");
        JButton btnOrder = new JButton("Order Management");

        Font buttonFont = new Font("Arial", Font.BOLD, 14);
        btnClient.setFont(buttonFont);
        btnProduct.setFont(buttonFont);
        btnOrder.setFont(buttonFont);

        btnClient.addActionListener(e -> cardLayout.show(mainPanel, "Client"));
        btnProduct.addActionListener(e -> cardLayout.show(mainPanel, "Product"));
        btnOrder.addActionListener(e -> cardLayout.show(mainPanel, "Order"));

        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        navPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        navPanel.setBackground(new Color(230, 230, 250));
        navPanel.add(btnClient);
        navPanel.add(btnProduct);
        navPanel.add(btnOrder);

        add(navPanel, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Creates a wrapper panel for a view to maintain its layout.
     * @param view The view to wrap
     * @return The wrapper panel
     */
    private JPanel createView(JFrame view) {
        view.setVisible(false);

        JPanel wrapper = new JPanel(new BorderLayout());

        Container content = view.getContentPane();
        content.setLayout(view.getContentPane().getLayout());

        Component[] components = content.getComponents();
        for (Component comp : components) {
            wrapper.add(comp, getConstraintsForComponent(comp, view));
        }

        return wrapper;
    }

    /**
     * Determines the layout constraints for a component.
     * @param comp The component
     * @param originalFrame The original frame
     * @return The layout constraint string
     */

    private String getConstraintsForComponent(Component comp, JFrame originalFrame) {
        if (comp instanceof JScrollPane) {
            return BorderLayout.CENTER;
        }
        if (comp instanceof JPanel) {
            JPanel panel = (JPanel)comp;
            if (panel.getComponentCount() > 0 && panel.getComponent(0) instanceof JButton) {
                return BorderLayout.SOUTH;
            }
            return BorderLayout.NORTH;
        }
        return BorderLayout.CENTER;
    }
    /**
     * Main method to launch the application.
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        MainFrame frame= new MainFrame();
    }
}