package com.example.order_service.controller;

import com.example.order_service.dto.customer.CustomerRequestDTO;
import com.example.order_service.dto.customer.CustomerResponseDTO;
import com.example.order_service.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponseDTO save(@Valid @RequestBody CustomerRequestDTO request){
        return customerService.createCustomer(request);
    }

}
