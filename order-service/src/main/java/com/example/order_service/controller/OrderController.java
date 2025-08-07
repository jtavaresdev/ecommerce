package com.example.order_service.controller;

import com.example.order_service.dto.order.OrderRequestDTO;
import com.example.order_service.dto.order.OrderResponseDTO;
import com.example.order_service.dto.orderitem.OrderItemRequestDTO;
import com.example.order_service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    public OrderResponseDTO createOrder(@Valid @RequestBody
                                        OrderRequestDTO orderRequest,
                                        List<OrderItemRequestDTO> orderItems){

        return orderService.createOrder(orderRequest, orderItems);
    }


}
