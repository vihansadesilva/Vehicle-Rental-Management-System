
package vehiclerental;

import java.io.*;
import java.util.ArrayList;

// This class manages all vehicle records.
// OOP: Class and encapsulation.
public class VehicleManager {

    // Stores Vehicle objects.
    private ArrayList<Vehicle> vehicles;

    // CSV file for permanent storage.
    private final String FILE_NAME = "vehicles.csv";

    // Constructor: Loads existing vehicles.
    public VehicleManager() {
        vehicles = new ArrayList<>();
        loadVehicles();
    }

    // ADD: Adds a new vehicle.
    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        saveVehicles();
    }

    // VIEW: Returns all vehicles.
    public ArrayList<Vehicle> getAllVehicles() {
        return vehicles;
    }

    // SEARCH: Finds a vehicle using its ID.
    public Vehicle searchVehicle(String vehicleId) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleId().equalsIgnoreCase(vehicleId)) {
                return vehicle;
            }
        }
        return null;
    }

    // UPDATE: Updates vehicle availability.
    public boolean updateAvailability(String vehicleId, String availability) {
        Vehicle vehicle = searchVehicle(vehicleId);

        if (vehicle != null) {
            vehicle.setAvailability(availability);
            saveVehicles();
            return true;
        }

        return false;
    }

    // DELETE: Removes a vehicle.
    public boolean deleteVehicle(String vehicleId) {
        Vehicle vehicle = searchVehicle(vehicleId);

        if (vehicle != null) {
            vehicles.remove(vehicle);
            saveVehicles();
            return true;
        }

        return false;
    }

    // Saves all vehicle records to the CSV file.
    private void saveVehicles() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Vehicle vehicle : vehicles) {
                writer.println(
                    vehicle.getVehicleId() + "," +
                    vehicle.getBrand() + "," +
                    vehicle.getModel() + "," +
                    vehicle.getRegistrationNumber() + "," +
                    vehicle.getVehicleType() + "," +
                    vehicle.getDailyRate() + "," +
                    vehicle.getAvailability()
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving vehicles: " + e.getMessage());
        }
    }

    // Allows the interface to save updated vehicle details.
    public void saveAllVehicles() {
        saveVehicles();
    }

    // Loads previously saved vehicles from the CSV file.
    private void loadVehicles() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length == 7) {
                    Vehicle vehicle = new Vehicle(
                        data[0], data[1], data[2], data[3],
                        data[4], Double.parseDouble(data[5]), data[6]
                    );

                    vehicles.add(vehicle);
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading vehicles: " + e.getMessage());
        }
    }
}
