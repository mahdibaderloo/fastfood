package com.app.pizza.product.dto;

import lombok.Builder;

@Builder
public record ProductResponseDto(

        Long id,
        String name,
        String description,
        Double price,
        Integer stock,
        String image,
        String categoryName
){}
