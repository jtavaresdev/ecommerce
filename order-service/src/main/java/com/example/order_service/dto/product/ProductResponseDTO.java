package com.example.order_service.dto.product;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@AllArgsConstructor
public class ProductResponseDTO {

    private UUID id;

    private String name;

    private String sku;

    private BigDecimal price;

    private int stock;

}
