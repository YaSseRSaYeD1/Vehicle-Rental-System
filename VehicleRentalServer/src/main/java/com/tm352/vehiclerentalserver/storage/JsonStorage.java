
package com.tm352.vehiclerentalserver.storage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;

import com.tm352.vehiclerentalserver.model.Vehicle;
import com.tm352.vehiclerentalserver.model.Customer;
import com.tm352.vehiclerentalserver.model.Rental;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import java.util.ArrayList;
import java.util.List;

public class JsonStorage {

    private static final Gson gson =
            new GsonBuilder().setPrettyPrinting().create();

    // Data directory inside the user's home directory
    private static final Path DATA_DIRECTORY =
            Paths.get(System.getProperty("user.home"),
                      "VehicleData");

    // JSON file paths
    private static final Path VEHICLES_FILE =
            DATA_DIRECTORY.resolve("vehicles.json");

    private static final Path CUSTOMERS_FILE =
            DATA_DIRECTORY.resolve("customers.json");

    private static final Path RENTALS_FILE =
            DATA_DIRECTORY.resolve("rentals.json");

    // List types for Gson
    private static final Type VEHICLES_TYPE =
            new TypeToken<List<Vehicle>>() {}.getType();

    private static final Type CUSTOMERS_TYPE =
            new TypeToken<List<Customer>>() {}.getType();

    private static final Type RENTALS_TYPE =
            new TypeToken<List<Rental>>() {}.getType();

    // Initialize JSON storage
    public JsonStorage() throws IOException {

        Files.createDirectories(DATA_DIRECTORY);

        createFileIfMissing(VEHICLES_FILE);
        createFileIfMissing(CUSTOMERS_FILE);
        createFileIfMissing(RENTALS_FILE);
    }

    // Create an empty JSON array if file does not exist
    private void createFileIfMissing(Path file)
            throws IOException {

        if (Files.notExists(file)) {

            Files.write(
                    file,
                    "[]".getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE_NEW
            );
        }
    }

    // Read JSON list
    private <T> List<T> readList(Path file, Type type)
            throws IOException {

        try (Reader reader = Files.newBufferedReader(
                file, StandardCharsets.UTF_8)) {

            JsonElement root = JsonParser.parseReader(reader);

            if (root == null || root.isJsonNull()) {
                return new ArrayList<>();
            }

            if (!root.isJsonArray()) {
                throw new IOException(
                        "Expected a JSON array in: " + file
                );
            }

            List<T> result = gson.fromJson(root, type);

            return result != null ? result : new ArrayList<>();

        } catch (JsonParseException ex) {

            throw new IOException(
                    "Invalid JSON file: " + file, ex
            );
        }
    }

    // Write JSON list
    private <T> void writeList(Path file, List<T> data)
            throws IOException {

        List<T> safeData =
                data != null ? data : new ArrayList<>();

        String json = gson.toJson(safeData);

        try (Writer writer = Files.newBufferedWriter(
                file,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {

            writer.write(json);
        }
    }

    // Load all vehicles
    public List<Vehicle> loadVehicles() throws IOException {
        return readList(VEHICLES_FILE, VEHICLES_TYPE);
    }

    // Save all vehicles
    public void saveVehicles(List<Vehicle> vehicles)
            throws IOException {

        writeList(VEHICLES_FILE, vehicles);
    }

    // Load all customers
    public List<Customer> loadCustomers() throws IOException {
        return readList(CUSTOMERS_FILE, CUSTOMERS_TYPE);
    }

    // Save all customers
    public void saveCustomers(List<Customer> customers)
            throws IOException {

        writeList(CUSTOMERS_FILE, customers);
    }

    // Load all rentals
    public List<Rental> loadRentals() throws IOException {
        return readList(RENTALS_FILE, RENTALS_TYPE);
    }

    // Save all rentals
    public void saveRentals(List<Rental> rentals)
            throws IOException {

        writeList(RENTALS_FILE, rentals);
    }

    // Get storage directory
    public Path getDataDirectory() {
        return DATA_DIRECTORY;
    }
}
