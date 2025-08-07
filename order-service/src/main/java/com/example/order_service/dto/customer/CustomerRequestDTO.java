package com.example.order_service.dto.customer;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerRequestDTO {

    @NotNull(message = "name is mandatory")
    private String name;

    @NotBlank
    @Email
    private String email;


}
