package aynaranolazco.aynara.service.impl;

import aynaranolazco.aynara.model.Customer;
import aynaranolazco.aynara.repository.CustomerRepository;
import aynaranolazco.aynara.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;

    public CustomerServiceImpl(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Customer> findAll() {
        return repository.findAll();
    }

    @Override
    public Customer save(Customer customer) {
        return repository.save(customer);
    }
}