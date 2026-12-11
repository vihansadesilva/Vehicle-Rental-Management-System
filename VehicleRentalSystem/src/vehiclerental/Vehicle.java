
package vehiclerental;

// This class represents one vehicle in our rental system.
public class Vehicle {

    // ENCAPSULATION:
    // Private variables prevent direct access from other classes.

    private String vehicleId;
    private String brand;
    private String model;
    private String registrationNumber;
    private String vehicleType;
    private double dailyRate;
    private String availability;

    // CONSTRUCTOR:
    // Initializes a vehicle when a new Vehicle object is created.
    public Vehicle(String vehicleId, String brand, String model,
                   String registrationNumber, String vehicleType,
                   double dailyRate, String availability) {

        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        this.dailyRate = dailyRate;
        this.availability = availability;
    }

    // GETTERS:
    // Allow other classes to retrieve private variable values.

    public String getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public String getAvailability() {
        return availability;
    }

    // SETTERS:
    // Allow controlled modification of private variables.

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setRegistrationNumber(String registrationNumber) {
        this.registrationNumber = registrationNumber;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }
}
