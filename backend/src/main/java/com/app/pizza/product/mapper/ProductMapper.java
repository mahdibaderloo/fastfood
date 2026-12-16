package com.app.pizza.product.mapper;

import com.app.pizza.product.dto.ProductResponseDto;
import com.app.pizza.product.entity.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductMapper {

    public ProductResponseDto buildProductResponse(Product product){
        return ProductResponseDto.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .image(product.getImage())
                .categoryName(product.getCategory().getName())
                .build();
    }
}
