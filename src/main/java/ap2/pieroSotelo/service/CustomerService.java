package ap2.pieroSotelo.service;

import ap2.pieroSotelo.model.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerService {

    //Definir metodo Listar Todos
    List<Customer> findAll();

    //Definir metodo Listar por Estado
    List<Customer> findByState(String state);

    //Definir metodo Listar por ID
    Optional<Customer> findById(Long id);

    //Definir metodo Registrar
    Customer save(Customer customer);

    //Definir metodo Actualizar
    Customer update(Customer customer);

    //Definir metodo Eliminar (Cambiar de Estado) por ID
    Customer delete(Long id);

    //Definir metodo Restaurar (Cambiar de Estado) por ID
    Customer restore(Long id);

}
