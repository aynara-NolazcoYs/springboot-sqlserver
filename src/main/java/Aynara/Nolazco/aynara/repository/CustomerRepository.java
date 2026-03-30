package aynaranolazco.aynara.repository;

import aynaranolazco.aynara.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}