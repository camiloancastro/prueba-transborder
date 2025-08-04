package transborder.com.prueba.customer_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import transborder.com.prueba.customer_service.entity.CustomerAddress;

import java.util.List;

@Repository
public interface CustomerAddressRepository extends JpaRepository<CustomerAddress, Long> {

    @Query("SELECT ca FROM CustomerAddress WHERE ca.customer.id = ?1")
    List<CustomerAddress> getAddressByCustomer(Long id);
}
