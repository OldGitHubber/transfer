package com.demo.microservice.service;

import com.demo.microservice.dto.CustomerDto;
import com.demo.microservice.entity.Customer;
import com.demo.microservice.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.demo.microservice.repository.CustomerRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

  private final CustomerRepository repo;

  public Customer create(CustomerDto dto) {
    Customer c = new Customer();
    c.setName(dto.getName());
    c.setEmail(dto.getEmail());
    return repo.save(c);
  }

  public List<Customer> getAll() {
    return repo.findAll();
  }

  public Customer update(Long id, CustomerDto dto) {
    Customer c = repo.findById(id)
            .orElseThrow(() -> new NotFoundException("Customer not found"));

    c.setName(dto.getName());
    c.setEmail(dto.getEmail());
    return repo.save(c);
  }

  public void delete(Long id) {
    if (!repo.existsById(id)) {
      throw new NotFoundException("Customer not found");
    }
    repo.deleteById(id);
  }
}

