package kauanrod.pvvcopias.service;

import kauanrod.pvvcopias.domain.entity.Customer;
import kauanrod.pvvcopias.dto.CustomerRequest;
import kauanrod.pvvcopias.dto.CustomerResponse;
import kauanrod.pvvcopias.exception.ResourceNotFoundException;
import kauanrod.pvvcopias.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerResponse create(CustomerRequest request) {
        Customer customer = Customer.builder()
                .name(request.name())
                .phone(request.phone())
                .notes(request.notes())
                .build();

        repository.save(customer);

        return toResponse(customer);
    }

    public List<CustomerResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public CustomerResponse findById(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        return toResponse(customer);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Customer not found");
        }

        repository.deleteById(id);
    }

    private CustomerResponse toResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getPhone(),
                customer.getNotes()
        );
    }
}