
package vehiclerental;

// Importing Java Swing components for designing the GUI
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// INHERITANCE: Login inherits JFrame.
// This allows Login to behave like a Java Swing window.
public class Login extends JFrame {

    // ENCAPSULATION: These variables are private.
    // They can only be accessed directly inside this class.
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    // Constructor: Runs automatically when a Login object is created.
    public Login() {

        // Set the window title and basic properties.
        setTitle("Vehicle Rental Management System");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Opens window in the center.

        // Main panel holds all login components.
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
        mainPanel.setBackground(Color.WHITE);

        // Heading of the login window.
        JLabel heading = new JLabel("VEHICLE RENTAL SYSTEM", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 21));
        heading.setForeground(new Color(25, 55, 90));

        JLabel subHeading = new JLabel("Administrator Login", SwingConstants.CENTER);
        subHeading.setFont(new Font("Arial", Font.PLAIN, 15));

        // Panel for the heading.
        JPanel headingPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        headingPanel.setBackground(Color.WHITE);
        headingPanel.add(heading);
        headingPanel.add(subHeading);

        // Creating username and password input fields.
        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);

        // Creating labels.
        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");

        // Arranging labels and input fields.
        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 15));
        formPanel.setBackground(Color.WHITE);
        formPanel.add(usernameLabel);
        formPanel.add(usernameField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        // Creating the login button.
        loginButton = new JButton("LOGIN");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(25, 55, 90));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);

        // EVENT HANDLING: ActionListener responds when the button is clicked.
        loginButton.addActionListener(e -> checkLogin());

        // Adding components to the main panel.
        mainPanel.add(headingPanel, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(loginButton, BorderLayout.SOUTH);

        // Displaying the main panel in the window.
        add(mainPanel);
    }

    // Method to check the administrator's login details.
    private void checkLogin() {

        // Getting the username and password entered by the administrator.
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        // Temporary administrator credentials for testing.
        // We can change these later.
        String correctUsername = "admin";
        String correctPassword = "admin123";

        // Checking whether the entered details are correct.
        if (username.equals(correctUsername)
                && password.equals(correctPassword)) {

            JOptionPane.showMessageDialog(this,
                    "Login Successful! Welcome, Administrator.");

            // OBJECT CREATION: Creating a Dashboard object.
                Dashboard dashboard = new Dashboard();

          // Displaying the dashboard after successful login.
                dashboard.setVisible(true);

          // Closing the login window.
                dispose();

        } else {

            // Displaying an error for incorrect credentials.
            JOptionPane.showMessageDialog(this,
                    "Invalid username or password!",
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // Main method: Starting point of the application.
    public static void main(String[] args) {

        // Creating a Login object and displaying the window.
        SwingUtilities.invokeLater(() -> {
            Login login = new Login();
            login.setVisible(true);
        });
    }
}
