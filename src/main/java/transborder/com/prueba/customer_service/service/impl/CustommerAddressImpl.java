package transborder.com.prueba.customer_service.service.impl;

import org.springframework.stereotype.Service;
import transborder.com.prueba.customer_service.repository.CustomerAddressRepository;
import transborder.com.prueba.customer_service.service.CustomerAddressService;


@Service
public class CustommerAddressImpl implements CustomerAddressService {

    private final CustomerAddressRepository customerAddressRepository;

    public CustommerAddressImpl(CustomerAddressRepository customerAddressRepository) {
        this.customerAddressRepository = customerAddressRepository;
    }

    @Override
    public void deleteAddressById(Long id) {
        customerAddressRepository.deleteById(id);
    }

}
