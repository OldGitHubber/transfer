package com.demo.microservice.controller;

import com.demo.microservice.dto.CustomerDto;
import com.demo.microservice.entity.Customer;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.demo.microservice.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {
  private final CustomerService service;

//  CustomerController(CustomerService customer) {
//    this.customer = customer;
//  }

//@PostMapping
//public ResponseEntity<Customer> create(@Valid @RequestBody CustomerDto dto) {
//  Customer customerResult = service.create(dto);
//  return ResponseEntity.status(201).body(customerResult);
//}

  @PostMapping // POST endpoint to handle POST /customers Equivalent to router.post("/customers", ...)
  public ResponseEntity<Customer> create(@Valid @RequestBody CustomerDto dto) {  // @valid is the body type is  same as dto types, @RequestBody copy body fields to dto
    return ResponseEntity.ok(service.create(dto));
  }


  @GetMapping
  public List<Customer> getAll() {
    List<Customer> result = service.getAll();
    return result;
  }


  @PutMapping("/{id}")
  public ResponseEntity<Customer> update(
          @PathVariable Long id,
          @Valid @RequestBody CustomerDto dto) {
    return ResponseEntity.ok(service.update(id, dto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.delete(id);
    return ResponseEntity.noContent().build();
  }


}
