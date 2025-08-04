package transborder.com.prueba.customer_service.util;

import org.mapstruct.Mapper;
import transborder.com.prueba.customer_service.entity.Customer;
import transborder.com.prueba.customer_service.entity.CustomerAddress;
import transborder.com.prueba.customer_service.pojos.request.CustomerAddressRequest;
import transborder.com.prueba.customer_service.pojos.request.CustomerRequest;
import transborder.com.prueba.customer_service.pojos.response.CustomerAddressResponse;
import transborder.com.prueba.customer_service.pojos.response.CustomerResponse;

@Mapper(componentModel = "spring")
public interface IMapper {

    CustomerResponse custommerToCustomerResponse(Customer customer);

    Customer toCustomer(CustomerRequest request);

    CustomerResponse toCustomerResponse(Customer customer);

    CustomerAddressResponse toCustomerAddressResponse(CustomerAddressRequest request);

    CustomerAddress toCustomerAddress(CustomerAddressRequest request);

    CustomerAddressResponse toCustomerAddress(CustomerAddress customerAddress);

}
