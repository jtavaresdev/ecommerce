package com.example.order_service.dto.order;

import com.example.order_service.dto.orderitem.OrderItemRequestDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class OrderRequestDTO {
    @NotNull
    @NotBlank
    private UUID customerID;
    @NotNull
    @NotBlank
    private List<OrderItemRequestDTO> items;
}
