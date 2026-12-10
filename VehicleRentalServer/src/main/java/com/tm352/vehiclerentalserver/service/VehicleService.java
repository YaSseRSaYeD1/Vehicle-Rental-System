
package com.tm352.vehiclerentalserver.service;

import com.tm352.vehiclerentalserver.model.Vehicle;
import com.tm352.vehiclerentalserver.storage.JsonStorage;

import java.io.IOException;
import java.util.List;

public class VehicleService {

    private final JsonStorage storage;

    // Constructor
    public VehicleService() {
        try {
            storage = new JsonStorage();
        } catch (IOException e) {
            throw new IllegalStateException(
                "Unable to initialize vehicle storage.", e
            );
        }
    }

    // 1. View all vehicles
    public List<Vehicle> getAllVehicles()
            throws IOException {

        return storage.loadVehicles();
    }

    // 2. Search vehicle by ID
    public Vehicle getVehicleById(String vehicleId)
            throws IOException {

        if (vehicleId == null || vehicleId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Vehicle ID is required."
            );
        }

        List<Vehicle> vehicles = storage.loadVehicles();

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getVehicleId().equalsIgnoreCase(
                    vehicleId.trim())) {

                return vehicle;
            }
        }

        return null;
    }

    // 3. Update vehicle information
    public Vehicle updateVehicle(
            String vehicleId,
            Vehicle updatedVehicle) throws IOException {

        if (updatedVehicle == null) {
            throw new IllegalArgumentException(
                "Vehicle information is required."
            );
        }

        if (updatedVehicle.getMake() == null
                || updatedVehicle.getMake().trim().isEmpty()
                || updatedVehicle.getModel() == null
                || updatedVehicle.getModel().trim().isEmpty()
                || updatedVehicle.getCategory() == null
                || updatedVehicle.getCategory().trim().isEmpty()
                || updatedVehicle.getPricePerDay() < 0) {

            throw new IllegalArgumentException(
                "Invalid vehicle information."
            );
        }

        List<Vehicle> vehicles = storage.loadVehicles();

        for (Vehicle vehicle : vehicles) {

            if (vehicle.getVehicleId().equalsIgnoreCase(
                    vehicleId.trim())) {

                vehicle.setMake(updatedVehicle.getMake());
                vehicle.setModel(updatedVehicle.getModel());
                vehicle.setCategory(updatedVehicle.getCategory());
                vehicle.setPricePerDay(
                    updatedVehicle.getPricePerDay()
                );
                vehicle.setAvailability(
                    updatedVehicle.isAvailability()
                );

                storage.saveVehicles(vehicles);

                return vehicle;
            }
        }

        return null;
    }
}
