package transborder.com.prueba.customer_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import transborder.com.prueba.customer_service.entity.Customer;
import transborder.com.prueba.customer_service.pojos.request.CreateDateRequest;
import transborder.com.prueba.customer_service.pojos.request.CustomerAddressRequest;
import transborder.com.prueba.customer_service.pojos.request.CustomerRequest;
import transborder.com.prueba.customer_service.pojos.response.CustomerAddressResponse;
import transborder.com.prueba.customer_service.pojos.response.CustomerResponse;
import transborder.com.prueba.customer_service.service.CustomerService;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getById(id));
    }

    @PostMapping(value = "/create")
    public ResponseEntity<CustomerResponse> createUser(@RequestBody CustomerRequest request) {
        return ResponseEntity.ok(customerService.create(request));
    }

    @PostMapping(value = "/{id}/add-address")
    public ResponseEntity<CustomerAddressResponse> addCustomerAddress(@PathVariable Long id, @RequestBody CustomerAddressRequest request) {
        return ResponseEntity.ok(customerService.addCustomerAddress(id, request));
    }

    @PostMapping(value = "{id}/list-clients-by-createDate")
    public ResponseEntity<Customer> getCustomersByDate(@PathVariable Long id,
                                                       @RequestBody CreateDateRequest request) {

        return ResponseEntity.ok(customerService.getCustomer(id, request));
    }

}
