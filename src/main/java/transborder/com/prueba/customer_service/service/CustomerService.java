package transborder.com.prueba.customer_service.service;

import transborder.com.prueba.customer_service.entity.Customer;
import transborder.com.prueba.customer_service.pojos.request.CreateDateRequest;
import transborder.com.prueba.customer_service.pojos.request.CustomerAddressRequest;
import transborder.com.prueba.customer_service.pojos.request.CustomerRequest;
import transborder.com.prueba.customer_service.pojos.response.CustomerAddressResponse;
import transborder.com.prueba.customer_service.pojos.response.CustomerResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface CustomerService extends CrudApiHandler<CustomerRequest, CustomerResponse> {

    CustomerAddressResponse addCustomerAddress(Long custommerId, CustomerAddressRequest request);

    List<Customer> getCustomer(LocalDateTime createdAt, CreateDateRequest request);
}
