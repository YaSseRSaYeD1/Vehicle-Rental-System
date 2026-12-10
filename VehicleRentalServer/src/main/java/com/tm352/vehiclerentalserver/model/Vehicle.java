
package com.tm352.vehiclerentalserver.model;

public class Vehicle {

    private String vehicleId;
    private String make;
    private String model;
    private String category;
    private double pricePerDay;
    private boolean availability;

    // Default constructor
    public Vehicle() {
    }

    // Parameterized constructor
    public Vehicle(String vehicleId, String make,
                   String model, String category,
                   double pricePerDay, boolean availability) {

        this.vehicleId = vehicleId;
        this.make = make;
        this.model = model;
        this.category = category;
        this.pricePerDay = pricePerDay;
        this.availability = availability;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }
}
