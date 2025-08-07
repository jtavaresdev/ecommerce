package com.example.order_service.service;

import com.example.order_service.dto.customer.CustomerRequestDTO;
import com.example.order_service.dto.customer.CustomerResponseDTO;
import com.example.order_service.model.Customer;
import com.example.order_service.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Transactional
    public CustomerResponseDTO createCustomer(@Valid @RequestBody CustomerRequestDTO requestDTO){

        if (customerRepository.existsByEmail(requestDTO.getEmail())){
            throw new RuntimeException("Email alredy registered");
        }
        Customer customer = new Customer();
        customer.setName(requestDTO.getName());
        customer.setEmail(requestDTO.getEmail());

        customerRepository.save(customer);

        return new CustomerResponseDTO(customer.getId(), customer.getName(), customer.getEmail());
    }
}
