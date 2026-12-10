
package com.tm352.vehiclerentalserver.resources;

import com.tm352.vehiclerentalserver.model.Customer;
import com.tm352.vehiclerentalserver.model.Rental;
import com.tm352.vehiclerentalserver.model.Vehicle;
import com.tm352.vehiclerentalserver.service.CustomerService;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.List;

@Path("customers")
@Produces(MediaType.APPLICATION_JSON)
public class CustomerRestResource {

    private final CustomerService customerService =
            new CustomerService();

    // Temporary demonstration customer account
    private static final String CUSTOMER_USERNAME = "C001";
    private static final String CUSTOMER_PASSWORD = "Customer@123";

    @Context
    private HttpHeaders headers;

    // Verify customer authentication
    private void requireCustomerAuthentication() {

        String authorization =
                headers.getHeaderString(
                    HttpHeaders.AUTHORIZATION
                );

        if (authorization == null
                || !authorization.regionMatches(
                    true, 0, "Basic ", 0, 6)) {

            throw new WebApplicationException(
                Response.status(Response.Status.UNAUTHORIZED)
                    .header("WWW-Authenticate", "Basic realm=\"Vehicle Rental\"")
                    .entity("Customer authentication required.")
                    .build()
            );
        }

        try {

            String encoded =
                    authorization.substring(6).trim();

            String decoded =
                    new String(
                        Base64.getDecoder().decode(encoded),
                        StandardCharsets.UTF_8
                    );

            int separator = decoded.indexOf(':');

            if (separator < 0) {
                throw new IllegalArgumentException(
                    "Invalid credentials."
                );
            }

            String username =
                    decoded.substring(0, separator);

            String password =
                    decoded.substring(separator + 1);

            boolean validPassword =
                    MessageDigest.isEqual(
                        CUSTOMER_PASSWORD.getBytes(StandardCharsets.UTF_8),
                        password.getBytes(StandardCharsets.UTF_8)
                    );

            if (!CUSTOMER_USERNAME.equals(username)
                    || !validPassword) {

                throw new IllegalArgumentException(
                    "Invalid customer credentials."
                );
            }

        } catch (IllegalArgumentException ex) {

            throw new WebApplicationException(
                Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Invalid customer credentials.")
                    .build()
            );
        }
    }

    // 1. View available vehicles
    @GET
    @Path("vehicles")
    public List<Vehicle> getAvailableVehicles() {

        requireCustomerAuthentication();

        try {
            return customerService.getAvailableVehicles();

        } catch (IOException ex) {
            throw new WebApplicationException(
                "Unable to retrieve available vehicles.",
                Response.Status.INTERNAL_SERVER_ERROR
            );
        }
    }

    // 2. View customer profile
    @GET
    @Path("profile")
    public Customer getCustomerProfile() {

        requireCustomerAuthentication();

        try {

            Customer customer =
                    customerService.getCustomerProfile(
                        CUSTOMER_USERNAME
                    );

            if (customer == null) {
                throw new WebApplicationException(
                    Response.Status.NOT_FOUND
                );
            }

            return customer;

        } catch (IOException ex) {
            throw new WebApplicationException(
                "Unable to retrieve customer profile.",
                Response.Status.INTERNAL_SERVER_ERROR
            );
        }
    }

    // 3. View customer rental history
    @GET
    @Path("history")
    public List<Rental> getRentalHistory() {

        requireCustomerAuthentication();

        try {

            List<Rental> history =
                    customerService.getCustomerRentalHistory(
                        CUSTOMER_USERNAME
                    );

            if (history == null) {
                throw new WebApplicationException(
                    Response.Status.NOT_FOUND
                );
            }

            return history;

        } catch (IOException ex) {
            throw new WebApplicationException(
                "Unable to retrieve rental history.",
                Response.Status.INTERNAL_SERVER_ERROR
            );
        }
    }
}
