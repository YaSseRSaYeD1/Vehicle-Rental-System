
package com.tm352.rentalstaffclient;

import com.tm352.rentalstaffclient.soap.VehicleSoapService;
import com.tm352.rentalstaffclient.soap.VehicleSoapService_Service;

import jakarta.xml.ws.BindingProvider;
import jakarta.xml.ws.handler.MessageContext;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;

public class SoapConnection {

    private final VehicleSoapService soapPort;

    public SoapConnection(String username, String password) {

        VehicleSoapService_Service service =
                new VehicleSoapService_Service();

        soapPort = service.getVehicleSoapPort();

        String credentials = username + ":" + password;

        String encodedCredentials =
                Base64.getEncoder().encodeToString(
                    credentials.getBytes(StandardCharsets.UTF_8)
                );

        Map<String, List<String>> headers = new HashMap<>();

        headers.put(
            "Authorization",
            Collections.singletonList(
                "Basic " + encodedCredentials
            )
        );

        BindingProvider provider = (BindingProvider) soapPort;

        provider.getRequestContext().put(
            MessageContext.HTTP_REQUEST_HEADERS,
            headers
        );
    }

    public VehicleSoapService getSoapPort() {
        return soapPort;
    }
}
