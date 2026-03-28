package kauanrod.pvvcopias.repository;

import kauanrod.pvvcopias.domain.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}