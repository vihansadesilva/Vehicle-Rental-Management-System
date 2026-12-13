
package vehiclerental;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// INHERITANCE: Dashboard inherits JFrame to create a window.
public class Dashboard extends JFrame {

    // ENCAPSULATION: Private labels store dashboard statistics.
    private JLabel totalVehiclesLabel;
    private JLabel availableVehiclesLabel;
    private JLabel rentedVehiclesLabel;

    // Connects Dashboard with vehicle records.
    private VehicleManager manager;

    // Constructor: Builds the Dashboard interface.
    public Dashboard() {

        manager = new VehicleManager();

        setTitle("Vehicle Rental Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main container.
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(245, 247, 250));

        // ================= SIDEBAR =================

        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(25, 45, 75));
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBorder(BorderFactory.createEmptyBorder(25, 15, 25, 15));

        JLabel systemTitle = new JLabel("VEHICLE RENTAL");
        systemTitle.setFont(new Font("Arial", Font.BOLD, 20));
        systemTitle.setForeground(Color.WHITE);
        systemTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("MANAGEMENT SYSTEM");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 11));
        subtitle.setForeground(new Color(190, 205, 225));
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(systemTitle);
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(subtitle);
        sidebar.add(Box.createVerticalStrut(45));

        JButton dashboardButton = createMenuButton("Dashboard");
        JButton vehiclesButton = createMenuButton("Vehicle Management");
        JButton customersButton = createMenuButton("Customer Management");
JButton rentalsButton = createMenuButton("Rental Management");
JButton recordsButton = createMenuButton("Rental Records");
JButton returnsButton = createMenuButton("Vehicle Returns");
JButton logoutButton = createMenuButton("Logout");
        sidebar.add(dashboardButton);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(vehiclesButton);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(customersButton);
        sidebar.add(Box.createVerticalStrut(12));
        sidebar.add(rentalsButton);
sidebar.add(Box.createVerticalStrut(12));
sidebar.add(recordsButton);
sidebar.add(Box.createVerticalStrut(12));
sidebar.add(returnsButton);
sidebar.add(Box.createVerticalGlue());
        sidebar.add(Box.createVerticalGlue());

        sidebar.add(logoutButton);

        // ================= MAIN CONTENT =================

        JPanel content = new JPanel(new BorderLayout(20, 25));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Dashboard heading.
        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBackground(new Color(245, 247, 250));

        JLabel heading = new JLabel("Admin Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 30));
        heading.setForeground(new Color(25, 45, 75));

        JLabel welcome = new JLabel(
                "Welcome! Manage your vehicle rental system here.");
        welcome.setFont(new Font("Arial", Font.PLAIN, 15));
        welcome.setForeground(new Color(100, 110, 125));

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(welcome);

        // ================= STATISTICS CARDS =================

        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 20, 20));
        cardsPanel.setBackground(new Color(245, 247, 250));

        totalVehiclesLabel = new JLabel("0");
        availableVehiclesLabel = new JLabel("0");
        rentedVehiclesLabel = new JLabel("0");

        cardsPanel.add(createCard(
                "TOTAL VEHICLES", totalVehiclesLabel,
                new Color(52, 120, 220)));

        cardsPanel.add(createCard(
                "AVAILABLE VEHICLES", availableVehiclesLabel,
                new Color(35, 160, 110)));

        cardsPanel.add(createCard(
                "RENTED VEHICLES", rentedVehiclesLabel,
                new Color(230, 145, 45)));

        // ================= INFORMATION PANEL =================

        JPanel infoPanel = new JPanel(new BorderLayout());
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 238)),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)));

        JLabel infoTitle = new JLabel("Vehicle Rental Management");
        infoTitle.setFont(new Font("Arial", Font.BOLD, 20));
        infoTitle.setForeground(new Color(25, 45, 75));

        JLabel infoText = new JLabel(
                "<html>Use the navigation menu to manage vehicles, "
                + "customers and rental activities.<br><br>"
                + "Keep your vehicle records updated to ensure "
                + "smooth rental operations.</html>");

        infoText.setFont(new Font("Arial", Font.PLAIN, 14));
        infoText.setForeground(new Color(90, 100, 115));

        JPanel infoContent = new JPanel();
        infoContent.setLayout(new BoxLayout(infoContent, BoxLayout.Y_AXIS));
        infoContent.setBackground(Color.WHITE);

        infoContent.add(infoTitle);
        infoContent.add(Box.createVerticalStrut(15));
        infoContent.add(infoText);

        infoPanel.add(infoContent, BorderLayout.CENTER);

        // Add sections to content.
        content.add(headingPanel, BorderLayout.NORTH);
        content.add(cardsPanel, BorderLayout.CENTER);
        content.add(infoPanel, BorderLayout.SOUTH);

        // ================= BUTTON ACTIONS =================

        vehiclesButton.addActionListener(e -> {
            new VehicleManagement().setVisible(true);
        });

        customersButton.addActionListener(e -> {
    new CustomerManagement().setVisible(true);
});
    rentalsButton.addActionListener(e -> {
    new RentVehicle().setVisible(true);
});

recordsButton.addActionListener(e -> {
    new RentalRecords().setVisible(true);
});
returnsButton.addActionListener(e -> {
    new ReturnVehicle().setVisible(true);
});
        dashboardButton.addActionListener(e -> {
            refreshVehicleCounts();
        });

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

        // Refresh statistics when Dashboard becomes active.
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                refreshVehicleCounts();
            }
        });

        // Assemble the complete window.
        mainPanel.add(sidebar, BorderLayout.WEST);
        mainPanel.add(content, BorderLayout.CENTER);

        add(mainPanel);

        refreshVehicleCounts();
    }

    // Creates reusable navigation buttons.
    private JButton createMenuButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(25, 45, 75));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);

        button.setMaximumSize(new Dimension(200, 45));
        button.setPreferredSize(new Dimension(200, 45));

        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 10));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // Creates reusable statistics cards.
    private JPanel createCard(String title, JLabel valueLabel, Color accent) {

        JPanel card = new JPanel(new BorderLayout(10, 15));

        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 230, 238)),
                BorderFactory.createEmptyBorder(25, 20, 25, 20)));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 13));
        titleLabel.setForeground(new Color(100, 110, 125));

        valueLabel.setFont(new Font("Arial", Font.BOLD, 36));
        valueLabel.setForeground(accent);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    // Updates statistics using the vehicle records.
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

        totalVehiclesLabel.setText(String.valueOf(total));
        availableVehiclesLabel.setText(String.valueOf(available));
        rentedVehiclesLabel.setText(String.valueOf(rented));
    }
}
