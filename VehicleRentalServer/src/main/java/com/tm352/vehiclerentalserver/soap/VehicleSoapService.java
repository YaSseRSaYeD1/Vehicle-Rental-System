
package com.tm352.vehiclerentalserver.soap;

import com.tm352.vehiclerentalserver.model.Vehicle;
import com.tm352.vehiclerentalserver.service.VehicleService;

import jakarta.annotation.Resource;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.xml.ws.WebServiceContext;
import jakarta.xml.ws.WebServiceException;
import jakarta.xml.ws.handler.MessageContext;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@WebService(
    serviceName = "VehicleSoapService",
    portName = "VehicleSoapPort",
    targetNamespace = "http://soap.vehiclerental.tm352.com/"
)
public class VehicleSoapService {

    @Resource
    private WebServiceContext webServiceContext;

    private final VehicleService vehicleService =
            new VehicleService();

    // Demonstration staff credentials
    private static final String STAFF_USERNAME = "staff";
    private static final String STAFF_PASSWORD = "Staff@123";

    // Verify staff authentication
    private void requireStaffAuthentication() {

        if (webServiceContext == null) {
            throw new WebServiceException(
                "SOAP security context is unavailable."
            );
        }

        MessageContext context =
                webServiceContext.getMessageContext();

        Object rawHeaders =
                context.get(MessageContext.HTTP_REQUEST_HEADERS);

        if (!(rawHeaders instanceof Map)) {
            throw new WebServiceException(
                "Staff authentication required."
            );
        }

        Map<?, ?> headers = (Map<?, ?>) rawHeaders;

        String authorization = null;

        for (Map.Entry<?, ?> entry : headers.entrySet()) {

            if (entry.getKey() != null
                    && "Authorization".equalsIgnoreCase(
                            entry.getKey().toString())) {

                Object value = entry.getValue();

                if (value instanceof List
                        && !((List<?>) value).isEmpty()) {

                    authorization =
                            String.valueOf(
                                ((List<?>) value).get(0)
                            );
                }

                break;
            }
        }

        if (authorization == null
                || !authorization.regionMatches(
                        true, 0, "Basic ", 0, 6)) {

            throw new WebServiceException(
                "Staff authentication required."
            );
        }

        try {

            String encodedCredentials =
                    authorization.substring(6).trim();

            byte[] decodedBytes =
                    Base64.getDecoder().decode(encodedCredentials);

            String credentials =
                    new String(decodedBytes, StandardCharsets.UTF_8);

            int separator = credentials.indexOf(':');

            if (separator < 0) {
                throw new WebServiceException(
                    "Invalid staff credentials."
                );
            }

            String username =
                    credentials.substring(0, separator);

            String password =
                    credentials.substring(separator + 1);

            boolean validPassword =
                    MessageDigest.isEqual(
                        STAFF_PASSWORD.getBytes(StandardCharsets.UTF_8),
                        password.getBytes(StandardCharsets.UTF_8)
                    );

            if (!STAFF_USERNAME.equals(username)
                    || !validPassword) {

                throw new WebServiceException(
                    "Invalid staff credentials."
                );
            }

        } catch (IllegalArgumentException ex) {

            throw new WebServiceException(
                "Invalid authentication format."
            );
        }
    }

    // 1. View all vehicles
    @WebMethod(operationName = "getAllVehicles")
    public List<Vehicle> getAllVehicles() {

        requireStaffAuthentication();

        try {
            return vehicleService.getAllVehicles();

        } catch (IOException ex) {
            throw new WebServiceException(
                "Unable to retrieve vehicles.", ex
            );
        }
    }

    // 2. Search vehicle by ID
    @WebMethod(operationName = "searchVehicle")
    public Vehicle searchVehicle(
            @WebParam(name = "vehicleId") String vehicleId) {

        requireStaffAuthentication();

        if (vehicleId == null || vehicleId.trim().isEmpty()) {
            throw new WebServiceException(
                "Vehicle ID is required."
            );
        }

        try {

            Vehicle vehicle =
                    vehicleService.getVehicleById(vehicleId);

            if (vehicle == null) {
                throw new WebServiceException(
                    "Vehicle not found."
                );
            }

            return vehicle;

        } catch (IOException ex) {
            throw new WebServiceException(
                "Unable to search for vehicle.", ex
            );
        }
    }

    // 3. Update vehicle information
    @WebMethod(operationName = "updateVehicle")
    public Vehicle updateVehicle(
            @WebParam(name = "vehicleId") String vehicleId,
            @WebParam(name = "updatedVehicle") Vehicle updatedVehicle) {

        requireStaffAuthentication();

        if (vehicleId == null || vehicleId.trim().isEmpty()) {
            throw new WebServiceException(
                "Vehicle ID is required."
            );
        }

        try {

            Vehicle updated =
                    vehicleService.updateVehicle(
                        vehicleId, updatedVehicle
                    );

            if (updated == null) {
                throw new WebServiceException(
                    "Vehicle not found."
                );
            }

            return updated;

        } catch (IOException ex) {
            throw new WebServiceException(
                "Unable to update vehicle.", ex
            );
        }
    }
}
