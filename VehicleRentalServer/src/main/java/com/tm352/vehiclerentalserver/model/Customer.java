
package com.tm352.vehiclerentalserver.model;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    private String customerId;
    private String name;
    private String email;
    private List<Rental> rentedVehicles;

    // Default constructor
    public Customer() {
        this.rentedVehicles = new ArrayList<>();
    }

    // Parameterized constructor
    public Customer(String customerId, String name,
                    String email, List<Rental> rentedVehicles) {

        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.rentedVehicles = rentedVehicles != null
                ? rentedVehicles : new ArrayList<>();
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Rental> getRentedVehicles() {
        return rentedVehicles;
    }

    public void setRentedVehicles(List<Rental> rentedVehicles) {
        this.rentedVehicles = rentedVehicles != null
                ? rentedVehicles : new ArrayList<>();
    }
}
