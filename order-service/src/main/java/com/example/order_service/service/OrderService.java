package com.example.order_service.service;

import com.example.order_service.dto.order.OrderRequestDTO;
import com.example.order_service.dto.order.OrderResponseDTO;
import com.example.order_service.dto.orderitem.OrderItemRequestDTO;
import com.example.order_service.model.Order;
import com.example.order_service.model.OrderItem;
import com.example.order_service.model.Product;
import com.example.order_service.repository.CustomerRepository;
import com.example.order_service.repository.OrderRepository;
import com.example.order_service.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Transactional
    public OrderResponseDTO createOrder(@Valid @RequestBody
                                        OrderRequestDTO orderRequest,
                                        List<OrderItemRequestDTO> orderItems){

        if (orderItems.isEmpty() || orderItems == null){
            throw new IllegalArgumentException("A lista nao pdoe ser vazia");
        }
        Order order = new Order();
        order.setCustomer(customerRepository.findById(
                orderRequest.getCustomerID())
                .orElseThrow(() -> new EntityNotFoundException("Cliente nao encontrado")));
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(Order.Status.CREATED);
        orderRepository.save(order);

        List<OrderItem> savedItems = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderItemRequestDTO itemRequest: orderItems){

            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQuantity(itemRequest.getQuantity());
            item.setUnit_price(product.getPrice());
            item.setSubtotal(item.getUnit_price().multiply(BigDecimal.valueOf(item.getQuantity())));

            savedItems.add(item);
            totalAmount = totalAmount.add(item.getSubtotal());

        }
        order.setItems(savedItems);
        order.setTotalAmount(totalAmount);

        orderRepository.save(order);

        return convertToDTO(order);

    }

    private OrderResponseDTO convertToDTO(Order order){
        OrderResponseDTO responseDTO = new OrderResponseDTO();
        responseDTO.setId(order.getId());
        responseDTO.setOrderDate(order.getOrderDate());
        responseDTO.setStatus(order.getStatus());
        responseDTO.setCustomer(order.getCustomer());
        responseDTO.setItems(order.getItems());
        responseDTO.setTotalAmount(order.getTotalAmount());
        return responseDTO;
    }

}
