
package com.tm352.vehiclerentalserver.model;

public class Rental {

    private String rentalId;
    private String vehicleId;
    private String startDate;
    private String endDate;
    private double totalCost;

    // Default constructor
    public Rental() {
    }

    // Parameterized constructor
    public Rental(String rentalId, String vehicleId,
                  String startDate, String endDate,
                  double totalCost) {

        this.rentalId = rentalId;
        this.vehicleId = vehicleId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalCost = totalCost;
    }

    public String getRentalId() {
        return rentalId;
    }

    public void setRentalId(String rentalId) {
        this.rentalId = rentalId;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }
}
