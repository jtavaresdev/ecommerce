package com.example.order_service.dto.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductResquestDTO {

    @NotNull
    private String name;
    @NotNull
    private String sku;

    @NotBlank
    private BigDecimal price;

    private int stock;
}
