
package com.tm352.vehiclerentalserver.service;

import com.tm352.vehiclerentalserver.model.Vehicle;
import com.tm352.vehiclerentalserver.model.Customer;
import com.tm352.vehiclerentalserver.model.Rental;
import com.tm352.vehiclerentalserver.storage.JsonStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {

    private final JsonStorage storage;

    // Constructor
    public CustomerService() {
        try {
            storage = new JsonStorage();
        } catch (IOException e) {
            throw new IllegalStateException(
                "Unable to initialize customer storage.", e
            );
        }
    }

    // 1. View all available vehicles
    public List<Vehicle> getAvailableVehicles()
            throws IOException {

        List<Vehicle> vehicles = storage.loadVehicles();

        List<Vehicle> availableVehicles = new ArrayList<>();

        for (Vehicle vehicle : vehicles) {

            if (vehicle.isAvailability()) {
                availableVehicles.add(vehicle);
            }
        }

        return availableVehicles;
    }

    // 2. View customer profile
    public Customer getCustomerProfile(String customerId)
            throws IOException {

        if (customerId == null || customerId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Customer ID is required."
            );
        }

        List<Customer> customers = storage.loadCustomers();

        for (Customer customer : customers) {

            if (customer.getCustomerId().equalsIgnoreCase(
                    customerId.trim())) {

                return customer;
            }
        }

        return null;
    }

    // 3. View customer rental history
    public List<Rental> getCustomerRentalHistory(String customerId)
            throws IOException {

        Customer customer = getCustomerProfile(customerId);

        if (customer == null) {
            return null;
        }

        if (customer.getRentedVehicles() == null) {
            return new ArrayList<>();
        }

        return customer.getRentedVehicles();
    }
}
