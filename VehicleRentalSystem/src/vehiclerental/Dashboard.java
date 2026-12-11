
package vehiclerental;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// INHERITANCE: Dashboard extends JFrame to create a window.
public class Dashboard extends JFrame {

    // ENCAPSULATION: Private components belong to this class.
    private JLabel totalVehiclesLabel;
    private JLabel availableVehiclesLabel;
    private JLabel rentedVehiclesLabel;
    // Connects the Dashboard to vehicle records.
private VehicleManager manager;

    // Constructor: Builds the dashboard when an object is created.
    public Dashboard() {
        manager = new VehicleManager();

        setTitle("Vehicle Rental Management System - Dashboard");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main container using BorderLayout.
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);

        // Sidebar navigation panel.
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new GridLayout(6, 1, 5, 10));
        sidebar.setBackground(new Color(25, 45, 75));
        sidebar.setPreferredSize(new Dimension(200, 0));

        JLabel systemTitle = new JLabel(" VEHICLE RENTAL");
        systemTitle.setForeground(Color.WHITE);
        systemTitle.setFont(new Font("Arial", Font.BOLD, 17));

        JButton dashboardButton = new JButton("Dashboard");
        JButton vehiclesButton = new JButton("Vehicle Management");
        JButton customersButton = new JButton("Customer Management");
        JButton rentalsButton = new JButton("Rental Management");
        JButton logoutButton = new JButton("Logout");

        // Adding navigation buttons to the sidebar.
        sidebar.add(systemTitle);
        sidebar.add(dashboardButton);
        sidebar.add(vehiclesButton);
        sidebar.add(customersButton);
        sidebar.add(rentalsButton);
        sidebar.add(logoutButton);

        // Main dashboard content.
        JPanel content = new JPanel(new BorderLayout(15, 20));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JLabel heading = new JLabel("Admin Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(new Color(25, 45, 75));

        JLabel welcome = new JLabel("Welcome to Vehicle Rental Management System");
        welcome.setFont(new Font("Arial", Font.PLAIN, 15));

        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        headingPanel.setBackground(new Color(245, 247, 250));
        headingPanel.add(heading);
        headingPanel.add(welcome);

        // Creating summary cards.
        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        cardsPanel.setBackground(new Color(245, 247, 250));

        totalVehiclesLabel = new JLabel("Total Vehicles: 0");
        availableVehiclesLabel = new JLabel("Available: 0");
        rentedVehiclesLabel = new JLabel("Rented: 0");

        cardsPanel.add(createCard(totalVehiclesLabel));
        cardsPanel.add(createCard(availableVehiclesLabel));
        cardsPanel.add(createCard(rentedVehiclesLabel));

        content.add(headingPanel, BorderLayout.NORTH);
        content.add(cardsPanel, BorderLayout.CENTER);
        // Refreshes statistics whenever the Dashboard becomes active.
addWindowListener(new WindowAdapter() {
    @Override
    public void windowActivated(WindowEvent e) {
        refreshVehicleCounts();
    }
});

        // Opens the Vehicle Management window.
vehiclesButton.addActionListener(e -> {
    new VehicleManagement().setVisible(true);
});
        customersButton.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Customer Management module."));

        rentalsButton.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "Rental Management module."));

        dashboardButton.addActionListener(e ->
                JOptionPane.showMessageDialog(this,
                        "You are already on the Dashboard."));

        logoutButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION);

            if (choice == JOptionPane.YES_OPTION) {
                new Login().setVisible(true);
                dispose();
            }
        });

        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(content, BorderLayout.CENTER);

        add(mainPanel);
    }

    // METHOD: Creates a reusable summary card.
    private JPanel createCard(JLabel label) {

        JPanel card = new JPanel(new GridBagLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        label.setFont(new Font("Arial", Font.BOLD, 16));
        card.add(label);

        return card;
    }
    // Updates the vehicle statistics on the Dashboard.
private void refreshVehicleCounts() {

    int total = 0;
    int available = 0;
    int rented = 0;

    for (Vehicle vehicle : manager.getAllVehicles()) {

        total++;

        if (vehicle.getAvailability().equalsIgnoreCase("Available")) {
            available++;
        }

        if (vehicle.getAvailability().equalsIgnoreCase("Rented")) {
            rented++;
        }
    }

    totalVehiclesLabel.setText("Total Vehicles: " + total);
    availableVehiclesLabel.setText("Available: " + available);
    rentedVehiclesLabel.setText("Rented: " + rented);
}
}
