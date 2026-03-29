package ap2.pieroSotelo.repository;

import ap2.pieroSotelo.model.Customer;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    //Definir metodo Listar por Estado
    List<Customer> findByState(String state);
}