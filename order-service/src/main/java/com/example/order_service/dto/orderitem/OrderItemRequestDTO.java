package com.example.order_service.dto.orderitem;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class OrderItemRequestDTO {
    @NotNull
    @NotEmpty
    private UUID productId;
    @NotNull
    @NotEmpty
    private int quantity;

}
