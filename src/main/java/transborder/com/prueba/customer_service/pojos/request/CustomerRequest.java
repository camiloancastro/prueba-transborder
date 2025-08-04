package transborder.com.prueba.customer_service.pojos.request;

import javax.validation.constraints.Email;
import java.util.List;

public class CustomerRequest {

    private String firstName;
    private String lastName;
    @Email
    private String email;

    private List<CustomerAddressRequest> customerAddressRequest;
}
