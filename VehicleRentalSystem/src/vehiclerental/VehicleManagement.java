
package vehiclerental;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

// INHERITANCE: Extends JFrame to create a Java Swing window.
public class VehicleManagement extends JFrame {

    // OBJECT: VehicleManager handles vehicle records and file storage.
    private VehicleManager manager;

    // GUI input fields.
    private JTextField idField, brandField, modelField;
    private JTextField registrationField, typeField, rateField;
    private JTextField searchField;

    private JComboBox<String> availabilityBox;

    // Table components.
    private JTable vehicleTable;
    private DefaultTableModel tableModel;

    // CONSTRUCTOR: Creates the Vehicle Management screen.
    public VehicleManagement() {

        manager = new VehicleManager();

        setTitle("Vehicle Management");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // PROFESSIONAL HEADING: Creates a navy-blue title section.
JLabel heading = new JLabel(
    "VEHICLE MANAGEMENT", SwingConstants.CENTER
);

heading.setFont(new Font("Arial", Font.BOLD, 24));
heading.setForeground(Color.WHITE);
heading.setBackground(new Color(25, 45, 75));
heading.setOpaque(true);

heading.setBorder(
    BorderFactory.createEmptyBorder(20, 10, 20, 10)
);

add(heading, BorderLayout.NORTH);
        // Main panel.
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

       // FORM DESIGN: Creates a clean vehicle details section.
JPanel formPanel = new JPanel(new GridLayout(7, 2, 12, 12));

formPanel.setBackground(new Color(245, 247, 250));

formPanel.setBorder(BorderFactory.createCompoundBorder(
    BorderFactory.createTitledBorder("Vehicle Details"),
    BorderFactory.createEmptyBorder(15, 15, 15, 15)
));

        idField = new JTextField();
        brandField = new JTextField();
        modelField = new JTextField();
        registrationField = new JTextField();
        typeField = new JTextField();
        rateField = new JTextField();

        availabilityBox = new JComboBox<>(
            new String[]{"Available", "Rented", "Maintenance"}
        );
        // INPUT DESIGN: Improves text field appearance.
JTextField[] fields = {
    idField, brandField, modelField,
    registrationField, typeField, rateField
};

for (JTextField field : fields) {
    field.setFont(new Font("Arial", Font.PLAIN, 14));
    field.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(200, 210, 225)),
        BorderFactory.createEmptyBorder(5, 8, 5, 8)
    ));
}

        formPanel.add(new JLabel("Vehicle ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Brand:"));
        formPanel.add(brandField);

        formPanel.add(new JLabel("Model:"));
        formPanel.add(modelField);

        formPanel.add(new JLabel("Registration Number:"));
        formPanel.add(registrationField);

        formPanel.add(new JLabel("Vehicle Type:"));
        formPanel.add(typeField);

        formPanel.add(new JLabel("Daily Rate:"));
        formPanel.add(rateField);

        formPanel.add(new JLabel("Availability:"));
        formPanel.add(availabilityBox);

        mainPanel.add(formPanel, BorderLayout.NORTH);
        formPanel.setPreferredSize(new Dimension(0, 260));

        // Vehicle records table.
        String[] columns = {
            "Vehicle ID", "Brand", "Model", "Registration",
            "Type", "Daily Rate", "Availability"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            // Prevents users from editing table cells directly.
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        vehicleTable = new JTable(tableModel);
        // TABLE DESIGN: Improves the appearance of vehicle records.
vehicleTable.setRowHeight(28);
vehicleTable.setFont(new Font("Arial", Font.PLAIN, 13));

vehicleTable.getTableHeader().setFont(
    new Font("Arial", Font.BOLD, 13)
);

vehicleTable.getTableHeader().setBackground(
    new Color(25, 45, 75)
);

vehicleTable.getTableHeader().setForeground(Color.WHITE);

vehicleTable.setSelectionBackground(
    new Color(210, 225, 245)
);

vehicleTable.setSelectionForeground(Color.BLACK);

vehicleTable.setGridColor(new Color(230, 230, 230));

        JScrollPane scrollPane = new JScrollPane(vehicleTable);
        scrollPane.setBorder(
            BorderFactory.createTitledBorder("Vehicle Records")
        );

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        // Buttons.
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addButton = new JButton("Add Vehicle");
        JButton updateButton = new JButton("Update Vehicle");
        JButton deleteButton = new JButton("Delete Vehicle");
        JButton searchButton = new JButton("Search");
        JButton viewButton = new JButton("View All");
        JButton clearButton = new JButton("Clear");
        // BUTTON DESIGN: Applies a consistent professional style.
JButton[] buttons = {
    addButton, updateButton, deleteButton,
    searchButton, viewButton, clearButton
};

for (JButton button : buttons) {

    button.setFont(new Font("Arial", Font.BOLD, 12));
    button.setBackground(new Color(25, 45, 75));
    button.setForeground(Color.WHITE);

    button.setFocusPainted(false);
    button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
}

        searchField = new JTextField(10);
        // SEARCH DESIGN: Improves the search field appearance.
searchField.setFont(new Font("Arial", Font.PLAIN, 13));

searchField.setBorder(BorderFactory.createCompoundBorder(
    BorderFactory.createLineBorder(new Color(200, 210, 225)),
    BorderFactory.createEmptyBorder(7, 8, 7, 8)
));

searchField.setPreferredSize(new Dimension(130, 38));

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchField);
        buttonPanel.add(searchButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // EVENT HANDLING: Connects buttons to their actions.
        addButton.addActionListener(e -> addVehicle());
        updateButton.addActionListener(e -> updateVehicle());
        deleteButton.addActionListener(e -> deleteVehicle());
        searchButton.addActionListener(e -> searchVehicle());
        viewButton.addActionListener(e -> refreshTable());
        clearButton.addActionListener(e -> clearFields());

        // Selecting a table row fills the input form.
        vehicleTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                    && vehicleTable.getSelectedRow() != -1) {
                fillFormFromTable();
            }
        });

        // Display saved vehicle records.
        refreshTable();
    }

    // ADD: Creates a Vehicle object and stores it.
    private void addVehicle() {

        try {
            String id = idField.getText().trim();
            String brand = brandField.getText().trim();
            String model = modelField.getText().trim();
            String registration = registrationField.getText().trim();
            String type = typeField.getText().trim();
            String rateText = rateField.getText().trim();
            String availability =
                (String) availabilityBox.getSelectedItem();

            if (id.isEmpty() || brand.isEmpty() || model.isEmpty()
                    || registration.isEmpty() || type.isEmpty()
                    || rateText.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill all fields."
                );
                return;
            }

            if (manager.searchVehicle(id) != null) {
                JOptionPane.showMessageDialog(
                    this, "Vehicle ID already exists."
                );
                return;
            }
            // VALIDATION: Prevents duplicate vehicle registration numbers.
for (Vehicle existingVehicle : manager.getAllVehicles()) {

    if (existingVehicle.getRegistrationNumber()
            .equalsIgnoreCase(registration)) {

        JOptionPane.showMessageDialog(
            this, "Registration number already exists."
        );
        return;
    }
}

            double rate = Double.parseDouble(rateText);

            if (rate <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Daily rate must be greater than zero."
                );
                return;
            }

            // OBJECT CREATION: Creates a Vehicle object.
            Vehicle vehicle = new Vehicle(
                id, brand, model, registration,
                type, rate, availability
            );

            manager.addVehicle(vehicle);

            JOptionPane.showMessageDialog(
                this, "Vehicle added successfully!"
            );

            clearFields();
            refreshTable();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Please enter a valid daily rate."
            );
        }
    }

    // UPDATE: Updates the selected vehicle's details.
    private void updateVehicle() {

        int row = vehicleTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a vehicle first."
            );
            return;
        }

        try {
            String id = tableModel.getValueAt(row, 0).toString();

            Vehicle vehicle = manager.searchVehicle(id);

            if (vehicle == null) {
                JOptionPane.showMessageDialog(
                    this, "Vehicle not found."
                );
                return;
            }
// VALIDATION: Prevents duplicate registration numbers during updates.
String newRegistration = registrationField.getText().trim();

for (Vehicle existingVehicle : manager.getAllVehicles()) {

    // Excludes the vehicle currently being updated.
    if (!existingVehicle.getVehicleId().equalsIgnoreCase(id)
            && existingVehicle.getRegistrationNumber()
                    .equalsIgnoreCase(newRegistration)) {

        JOptionPane.showMessageDialog(
            this, "Registration number already exists."
        );
        return;
    }
}
            if (brandField.getText().trim().isEmpty()
                    || modelField.getText().trim().isEmpty()
                    || registrationField.getText().trim().isEmpty()
                    || typeField.getText().trim().isEmpty()
                    || rateField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this, "Please fill all fields."
                );
                return;
            }

            double rate = Double.parseDouble(rateField.getText().trim());

            if (rate <= 0) {
                JOptionPane.showMessageDialog(
                    this, "Daily rate must be greater than zero."
                );
                return;
            }

            // ENCAPSULATION: Uses setter methods to update private fields.
            vehicle.setBrand(brandField.getText().trim());
            vehicle.setModel(modelField.getText().trim());
            vehicle.setRegistrationNumber(
                registrationField.getText().trim()
            );
            vehicle.setVehicleType(typeField.getText().trim());
            vehicle.setDailyRate(rate);
            vehicle.setAvailability(
                (String) availabilityBox.getSelectedItem()
            );

            // Saves updated details to the CSV file.
            manager.saveAllVehicles();

            JOptionPane.showMessageDialog(
                this, "Vehicle updated successfully!"
            );

            clearFields();
            refreshTable();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Please enter a valid daily rate."
            );
        }
    }

    // DELETE: Removes the selected vehicle.
    private void deleteVehicle() {

        int row = vehicleTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a vehicle first."
            );
            return;
        }

        String id = tableModel.getValueAt(row, 0).toString();

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this vehicle?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            if (manager.deleteVehicle(id)) {
                JOptionPane.showMessageDialog(
                    this, "Vehicle deleted successfully!"
                );

                clearFields();
                refreshTable();
            }
        }
    }

    // SEARCH: Finds a vehicle using its ID.
    private void searchVehicle() {

        String id = searchField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Enter a vehicle ID to search."
            );
            return;
        }

        Vehicle vehicle = manager.searchVehicle(id);

        tableModel.setRowCount(0);

        if (vehicle != null) {
            addVehicleToTable(vehicle);
        } else {
            JOptionPane.showMessageDialog(
                this, "Vehicle not found."
            );
        }
    }

    // VIEW: Displays all vehicles.
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Vehicle vehicle : manager.getAllVehicles()) {
            addVehicleToTable(vehicle);
        }
    }

    // Adds a vehicle's details to the table.
    private void addVehicleToTable(Vehicle vehicle) {

        tableModel.addRow(new Object[]{
            vehicle.getVehicleId(),
            vehicle.getBrand(),
            vehicle.getModel(),
            vehicle.getRegistrationNumber(),
            vehicle.getVehicleType(),
            vehicle.getDailyRate(),
            vehicle.getAvailability()
        });
    }

    // Copies selected table details into the form.
    private void fillFormFromTable() {

        int row = vehicleTable.getSelectedRow();

        idField.setText(tableModel.getValueAt(row, 0).toString());
        brandField.setText(tableModel.getValueAt(row, 1).toString());
        modelField.setText(tableModel.getValueAt(row, 2).toString());
        registrationField.setText(
            tableModel.getValueAt(row, 3).toString()
        );
        typeField.setText(tableModel.getValueAt(row, 4).toString());
        rateField.setText(tableModel.getValueAt(row, 5).toString());

        availabilityBox.setSelectedItem(
            tableModel.getValueAt(row, 6).toString()
        );

        // Vehicle ID cannot be changed during an update.
        idField.setEditable(false);
    }

    // CLEAR: Resets all input fields.
    private void clearFields() {

        idField.setText("");
        brandField.setText("");
        modelField.setText("");
        registrationField.setText("");
        typeField.setText("");
        rateField.setText("");
        searchField.setText("");

        availabilityBox.setSelectedIndex(0);

        idField.setEditable(true);
        vehicleTable.clearSelection();
    }
    // MAIN METHOD: Starting point for testing Vehicle Management.
public static void main(String[] args) {

    // Creates and displays the Vehicle Management window.
    SwingUtilities.invokeLater(() -> {
        new VehicleManagement().setVisible(true);
    });
}
}
