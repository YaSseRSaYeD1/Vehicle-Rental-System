
package com.tm352.rentalstaffclient;

import com.tm352.rentalstaffclient.soap.Vehicle;
import com.tm352.rentalstaffclient.soap.VehicleSoapService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.util.List;
import java.util.Collections;

public class DashboardFrame extends JFrame {

    private final VehicleSoapService soapPort;

    private JTable vehicleTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public DashboardFrame(SoapConnection connection) {

        soapPort = connection.getSoapPort();

        setTitle("Vehicle Rental System - Staff Dashboard");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createInterface();
        refreshVehicles();
    }

    private void createInterface() {

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(243, 246, 250));
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(25, 54, 82));
        header.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("VEHICLE RENTAL SYSTEM");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 23));

        JLabel subtitle = new JLabel("Staff Management Dashboard");
        subtitle.setForeground(Color.WHITE);

        JPanel heading = new JPanel(new GridLayout(2, 1, 5, 5));
        heading.setBackground(new Color(25, 54, 82));
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);

        // Search panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBackground(new Color(243, 246, 250));

        JLabel searchLabel = new JLabel("Vehicle ID:");
        searchField = new JTextField(18);

        JButton searchButton = createButton("SEARCH");
        JButton refreshButton = createButton("VIEW ALL");

        searchButton.addActionListener(e -> searchVehicle());
        refreshButton.addActionListener(e -> refreshVehicles());

        searchField.addActionListener(e -> searchVehicle());

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(refreshButton);

        // Vehicles table
        String[] columns = {
            "Vehicle ID",
            "Make",
            "Model",
            "Category",
            "Price / Day",
            "Available"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        vehicleTable = new JTable(tableModel);
        vehicleTable.setRowHeight(30);
        vehicleTable.setFont(new Font("Arial", Font.PLAIN, 13));
        vehicleTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane = new JScrollPane(vehicleTable);

        // Bottom buttons
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 10, 10)
        );

        buttonPanel.setBackground(new Color(243, 246, 250));

        JButton updateButton = createButton("UPDATE VEHICLE");

        updateButton.addActionListener(e -> updateVehicle());

        buttonPanel.add(updateButton);

        // Layout
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(243, 246, 250));

        centerPanel.add(searchPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setBackground(new Color(15, 145, 119));
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);

        return button;
    }

    // View all vehicles
    private void refreshVehicles() {

        try {

            List<Vehicle> vehicles =
                    soapPort.getAllVehicles();

            displayVehicles(vehicles);

        } catch (Exception ex) {

            showError("Unable to retrieve vehicles: "
                    + ex.getMessage());
        }
    }

    // Display vehicles in table
    private void displayVehicles(List<Vehicle> vehicles) {

        tableModel.setRowCount(0);

        for (Vehicle vehicle : vehicles) {

            tableModel.addRow(new Object[] {
                vehicle.getVehicleId(),
                vehicle.getMake(),
                vehicle.getModel(),
                vehicle.getCategory(),
                vehicle.getPricePerDay(),
                vehicle.isAvailability() ? "Yes" : "No"
            });
        }
    }

    // Search vehicle
    private void searchVehicle() {

        String vehicleId = searchField.getText().trim();

        if (vehicleId.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a Vehicle ID."
            );

            return;
        }

        try {

            Vehicle vehicle =
                    soapPort.searchVehicle(vehicleId);

            displayVehicles(Collections.singletonList(vehicle));

        } catch (Exception ex) {

            tableModel.setRowCount(0);

            showError("Vehicle not found or search failed.");
        }
    }

    // Update vehicle information
    private void updateVehicle() {

        int selectedRow = vehicleTable.getSelectedRow();

        if (selectedRow < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a vehicle first."
            );

            return;
        }

        String vehicleId =
                tableModel.getValueAt(selectedRow, 0).toString();

        try {

            Vehicle current =
                    soapPort.searchVehicle(vehicleId);

            JTextField makeField =
                    new JTextField(current.getMake());

            JTextField modelField =
                    new JTextField(current.getModel());

            JTextField categoryField =
                    new JTextField(current.getCategory());

            JTextField priceField =
                    new JTextField(
                        String.valueOf(current.getPricePerDay())
                    );

            JCheckBox availableBox =
                    new JCheckBox("Vehicle is available",
                            current.isAvailability());

            JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));

            form.add(new JLabel("Make:"));
            form.add(makeField);

            form.add(new JLabel("Model:"));
            form.add(modelField);

            form.add(new JLabel("Category:"));
            form.add(categoryField);

            form.add(new JLabel("Price Per Day:"));
            form.add(priceField);

            form.add(new JLabel("Availability:"));
            form.add(availableBox);

            int result = JOptionPane.showConfirmDialog(
                    this,
                    form,
                    "Update Vehicle - " + vehicleId,
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            double price =
                    Double.parseDouble(priceField.getText().trim());

            Vehicle updated = new Vehicle();

            updated.setVehicleId(vehicleId);
            updated.setMake(makeField.getText().trim());
            updated.setModel(modelField.getText().trim());
            updated.setCategory(categoryField.getText().trim());
            updated.setPricePerDay(price);
            updated.setAvailability(availableBox.isSelected());

            soapPort.updateVehicle(vehicleId, updated);

            JOptionPane.showMessageDialog(
                    this,
                    "Vehicle updated successfully!"
            );

            refreshVehicles();

        } catch (NumberFormatException ex) {

            showError("Please enter a valid price.");

        } catch (Exception ex) {

            showError("Unable to update vehicle: "
                    + ex.getMessage());
        }
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
