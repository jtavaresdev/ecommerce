package com.example.order_service.dto.order;

import com.example.order_service.model.Customer;
import com.example.order_service.model.Order;
import com.example.order_service.model.OrderItem;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
public class OrderResponseDTO {

    private UUID id;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
    private Order.Status status;
    private Customer customer;
    private List<OrderItem> items = new ArrayList<>();
}
