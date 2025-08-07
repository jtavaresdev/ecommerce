package com.example.order_service.controller;

import com.example.order_service.dto.product.ProductResponseDTO;
import com.example.order_service.dto.product.ProductResquestDTO;
import com.example.order_service.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/products")
public class ProductController {

    @Autowired
    private ProductService productService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponseDTO createProduct(@Valid @RequestBody ProductResquestDTO request){
        return productService.createProduct(request);
    }
}
