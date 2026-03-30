package aynaranolazco.aynara.service;

import aynaranolazco.aynara.model.Customer;
import java.util.List;

public interface CustomerService {

    List<Customer> findAll();
    Customer save(Customer customer);
}