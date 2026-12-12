
package vehiclerental;

import javax.swing.*;
import java.awt.*;

// INHERITANCE: Login inherits JFrame.
public class Login extends JFrame {

    // ENCAPSULATION: Private GUI components.
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    // Constructor.
    public Login() {

        setTitle("Vehicle Rental Management System");
        setSize(850, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main container.
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // ================= LEFT PANEL =================

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBackground(new Color(25, 45, 75));
        leftPanel.setBorder(
            BorderFactory.createEmptyBorder(100, 35, 80, 35)
        );

        JLabel brand = new JLabel("VEHICLE RENTAL");
        brand.setFont(new Font("Arial", Font.BOLD, 28));
        brand.setForeground(Color.WHITE);
        brand.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel system = new JLabel("MANAGEMENT SYSTEM");
        system.setFont(new Font("Arial", Font.PLAIN, 16));
        system.setForeground(new Color(200, 215, 235));
        system.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel icon = new JLabel("DRIVE YOUR JOURNEY");
        icon.setFont(new Font("Arial", Font.BOLD, 15));
        icon.setForeground(Color.WHITE);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(brand);
        leftPanel.add(Box.createVerticalStrut(12));
        leftPanel.add(system);
        leftPanel.add(Box.createVerticalStrut(45));
        leftPanel.add(icon);
        leftPanel.add(Box.createVerticalGlue());

        // ================= RIGHT PANEL =================

        JPanel rightPanel = new JPanel(new BorderLayout(15, 20));
        rightPanel.setBackground(new Color(245, 247, 250));
        rightPanel.setBorder(
            BorderFactory.createEmptyBorder(65, 55, 65, 55)
        );

        // Heading.
        JPanel headingPanel = new JPanel(
            new GridLayout(2, 1, 5, 5)
        );
        headingPanel.setBackground(new Color(245, 247, 250));

        JLabel heading = new JLabel("Welcome Back!");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(new Color(25, 45, 75));

        JLabel subtitle = new JLabel("Please login to your account");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(110, 120, 135));

        headingPanel.add(heading);
        headingPanel.add(subtitle);

        // Login form.
        JPanel formPanel = new JPanel(new GridLayout(4, 1, 8, 8));
        formPanel.setBackground(new Color(245, 247, 250));

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 13));

        usernameField = new JTextField();
        styleField(usernameField);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 13));

        passwordField = new JPasswordField();
        styleField(passwordField);

        formPanel.add(usernameLabel);
        formPanel.add(usernameField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        // Login button.
        loginButton = new JButton("LOGIN");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(25, 45, 75));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setBorder(
            BorderFactory.createEmptyBorder(12, 20, 12, 20)
        );
        loginButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        // EVENT HANDLING.
        loginButton.addActionListener(e -> checkLogin());

        // Allow Enter key to submit login.
        getRootPane().setDefaultButton(loginButton);

        rightPanel.add(headingPanel, BorderLayout.NORTH);
        rightPanel.add(formPanel, BorderLayout.CENTER);
        rightPanel.add(loginButton, BorderLayout.SOUTH);

        // Add both panels.
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);
    }

    // Reusable method for input field styling.
    private void styleField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 14));

        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(200, 210, 225)
            ),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
    }

    // Checks administrator login details.
    private void checkLogin() {

        String username = usernameField.getText().trim();
        String password = new String(
            passwordField.getPassword()
        );

        // Temporary administrator credentials.
        String correctUsername = "admin";
        String correctPassword = "admin123";

        if (username.equals(correctUsername)
                && password.equals(correctPassword)) {

            JOptionPane.showMessageDialog(
                this,
                "Login Successful! Welcome, Administrator."
            );

            // OBJECT CREATION: Creates Dashboard object.
            Dashboard dashboard = new Dashboard();

            dashboard.setVisible(true);
            dispose();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "Invalid username or password!",
                "Login Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Main method: Starts the application.
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Login login = new Login();
            login.setVisible(true);
        });
    }
}
