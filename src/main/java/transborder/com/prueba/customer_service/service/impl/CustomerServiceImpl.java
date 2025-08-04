package transborder.com.prueba.customer_service.service.impl;

import org.springframework.stereotype.Service;
import transborder.com.prueba.customer_service.entity.Customer;
import transborder.com.prueba.customer_service.pojos.request.CreateDateRequest;
import transborder.com.prueba.customer_service.pojos.request.CustomerAddressRequest;
import transborder.com.prueba.customer_service.pojos.request.CustomerRequest;
import transborder.com.prueba.customer_service.pojos.response.CustomerAddressResponse;
import transborder.com.prueba.customer_service.pojos.response.CustomerResponse;
import transborder.com.prueba.customer_service.repository.CustomerAddressRepository;
import transborder.com.prueba.customer_service.repository.CustomerRepository;
import transborder.com.prueba.customer_service.service.CustomerService;
import transborder.com.prueba.customer_service.util.IMapper;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerAddressRepository customerAddressRepository;
    private final IMapper mapper;

    public CustomerServiceImpl(CustomerRepository customerRepository, CustomerAddressRepository customerAddressRepository, IMapper mapper) {
        this.customerRepository = customerRepository;
        this.customerAddressRepository = customerAddressRepository;
        this.mapper = mapper;
    }

    @Override
    public CustomerResponse create(CustomerRequest request) {
        var customer = mapper.toCustomer(request);
        var customerSaved = customerRepository.save(customer);
        return mapper.toCustomerResponse(customerSaved);
    }

    @Override
    public CustomerResponse getById(Long id) {
        var customer = customerRepository.getById(id);
        return mapper.custommerToCustomerResponse(customer);
    }

    @Override
    public CustomerAddressResponse addCustomerAddress(Long custommerId, CustomerAddressRequest request) {
        var customer = customerRepository.getById(custommerId);
        var customerAddres = mapper.toCustomerAddress(request);
        customer.getCustomerAddresses().add(customerAddres);
        var customerAddressSaved = customerAddressRepository.save(customerAddres);
        return mapper.toCustomerAddress(customerAddressSaved);
    }


    @Override
    public List<Customer> getCustomer(LocalDateTime createdAt, CreateDateRequest request) {
        return customerRepository.findAll()
                .stream()
                .filter(c -> c.getCreateDate().equals(request.getCreateDate()))
                .collect(Collectors.toList());
    }


}
