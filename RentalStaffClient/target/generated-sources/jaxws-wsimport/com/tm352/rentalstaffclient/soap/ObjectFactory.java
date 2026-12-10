
package com.tm352.rentalstaffclient.soap;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tm352.rentalstaffclient.soap package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _GetAllVehicles_QNAME = new QName("http://soap.vehiclerental.tm352.com/", "getAllVehicles");
    private static final QName _GetAllVehiclesResponse_QNAME = new QName("http://soap.vehiclerental.tm352.com/", "getAllVehiclesResponse");
    private static final QName _SearchVehicle_QNAME = new QName("http://soap.vehiclerental.tm352.com/", "searchVehicle");
    private static final QName _SearchVehicleResponse_QNAME = new QName("http://soap.vehiclerental.tm352.com/", "searchVehicleResponse");
    private static final QName _UpdateVehicle_QNAME = new QName("http://soap.vehiclerental.tm352.com/", "updateVehicle");
    private static final QName _UpdateVehicleResponse_QNAME = new QName("http://soap.vehiclerental.tm352.com/", "updateVehicleResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tm352.rentalstaffclient.soap
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link GetAllVehicles }
     * 
     * @return
     *     the new instance of {@link GetAllVehicles }
     */
    public GetAllVehicles createGetAllVehicles() {
        return new GetAllVehicles();
    }

    /**
     * Create an instance of {@link GetAllVehiclesResponse }
     * 
     * @return
     *     the new instance of {@link GetAllVehiclesResponse }
     */
    public GetAllVehiclesResponse createGetAllVehiclesResponse() {
        return new GetAllVehiclesResponse();
    }

    /**
     * Create an instance of {@link SearchVehicle }
     * 
     * @return
     *     the new instance of {@link SearchVehicle }
     */
    public SearchVehicle createSearchVehicle() {
        return new SearchVehicle();
    }

    /**
     * Create an instance of {@link SearchVehicleResponse }
     * 
     * @return
     *     the new instance of {@link SearchVehicleResponse }
     */
    public SearchVehicleResponse createSearchVehicleResponse() {
        return new SearchVehicleResponse();
    }

    /**
     * Create an instance of {@link UpdateVehicle }
     * 
     * @return
     *     the new instance of {@link UpdateVehicle }
     */
    public UpdateVehicle createUpdateVehicle() {
        return new UpdateVehicle();
    }

    /**
     * Create an instance of {@link UpdateVehicleResponse }
     * 
     * @return
     *     the new instance of {@link UpdateVehicleResponse }
     */
    public UpdateVehicleResponse createUpdateVehicleResponse() {
        return new UpdateVehicleResponse();
    }

    /**
     * Create an instance of {@link Vehicle }
     * 
     * @return
     *     the new instance of {@link Vehicle }
     */
    public Vehicle createVehicle() {
        return new Vehicle();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAllVehicles }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAllVehicles }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.vehiclerental.tm352.com/", name = "getAllVehicles")
    public JAXBElement<GetAllVehicles> createGetAllVehicles(GetAllVehicles value) {
        return new JAXBElement<>(_GetAllVehicles_QNAME, GetAllVehicles.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAllVehiclesResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GetAllVehiclesResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.vehiclerental.tm352.com/", name = "getAllVehiclesResponse")
    public JAXBElement<GetAllVehiclesResponse> createGetAllVehiclesResponse(GetAllVehiclesResponse value) {
        return new JAXBElement<>(_GetAllVehiclesResponse_QNAME, GetAllVehiclesResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SearchVehicle }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link SearchVehicle }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.vehiclerental.tm352.com/", name = "searchVehicle")
    public JAXBElement<SearchVehicle> createSearchVehicle(SearchVehicle value) {
        return new JAXBElement<>(_SearchVehicle_QNAME, SearchVehicle.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SearchVehicleResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link SearchVehicleResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.vehiclerental.tm352.com/", name = "searchVehicleResponse")
    public JAXBElement<SearchVehicleResponse> createSearchVehicleResponse(SearchVehicleResponse value) {
        return new JAXBElement<>(_SearchVehicleResponse_QNAME, SearchVehicleResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UpdateVehicle }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link UpdateVehicle }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.vehiclerental.tm352.com/", name = "updateVehicle")
    public JAXBElement<UpdateVehicle> createUpdateVehicle(UpdateVehicle value) {
        return new JAXBElement<>(_UpdateVehicle_QNAME, UpdateVehicle.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UpdateVehicleResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link UpdateVehicleResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.vehiclerental.tm352.com/", name = "updateVehicleResponse")
    public JAXBElement<UpdateVehicleResponse> createUpdateVehicleResponse(UpdateVehicleResponse value) {
        return new JAXBElement<>(_UpdateVehicleResponse_QNAME, UpdateVehicleResponse.class, null, value);
    }

}
