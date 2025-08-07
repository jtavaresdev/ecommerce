package com.example.order_service.service;

import com.example.order_service.dto.product.ProductResponseDTO;
import com.example.order_service.dto.product.ProductResquestDTO;
import com.example.order_service.model.Product;
import com.example.order_service.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public ProductResponseDTO createProduct(@Valid @RequestBody ProductResquestDTO request){

        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());

        productRepository.save(product);

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStock()
        );
    }

    public List<Product> findAll(){
        return productRepository.findAll();
    }
}
