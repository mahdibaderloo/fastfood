package com.app.pizza.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductRequestDto (

        @NotBlank(message = "نام محصول الزامی است")
        String name,

        String description,

        @NotNull(message = "قیمت الزامی است")
        @Positive(message = "موجودی باید مثبت باشد")
        Double price,

        @NotNull(message = "موجودی الزامی است")
        @Positive(message = "موجودی باید مثبت باشد")
        Integer stock,

        String image,

        @NotNull(message = "دسته بندی الزامی است")
        Long categoryId
){}



