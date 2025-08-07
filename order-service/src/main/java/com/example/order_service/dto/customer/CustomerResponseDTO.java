package com.example.order_service.dto.customer;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class CustomerResponseDTO {
    private UUID id;
    private String name;
    private String email;
}
