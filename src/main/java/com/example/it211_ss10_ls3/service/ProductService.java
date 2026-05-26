package com.example.it211_ss10_ls3.service;

import com.example.it211_ss10_ls3.dto.ProductRequest;
import com.example.it211_ss10_ls3.entity.Product;
import com.example.it211_ss10_ls3.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product create(ProductRequest request) {

        Product product = Product.builder()
                .name(request.getName())
                .quantity(request.getQuantity())
                .sku(request.getSku())
                .build();

        log.info("Tạo sản phẩm SKU {}", request.getSku());

        return productRepository.save(product);
    }
}