package transborder.com.prueba.customer_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import transborder.com.prueba.customer_service.service.CustomerAddressService;

@RestController
@RequestMapping(value = "/api/v1/customer-address")
public class CustomerAddressController {

    private final CustomerAddressService customerAddressService;

    public CustomerAddressController(CustomerAddressService customerAddressService) {
        this.customerAddressService = customerAddressService;
    }



    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteCustomerAddres(@PathVariable Long id) {
        customerAddressService.deleteAddressById(id);
        return ResponseEntity.noContent().build();
    }
}
