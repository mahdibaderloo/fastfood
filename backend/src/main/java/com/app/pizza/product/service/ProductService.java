package com.app.pizza.product.service;

import com.app.pizza.category.entity.Category;
import com.app.pizza.category.repository.CategoryRepository;
import com.app.pizza.product.dto.ProductRequestDto;
import com.app.pizza.product.dto.ProductResponseDto;
import com.app.pizza.product.entity.Product;
import com.app.pizza.product.mapper.ProductMapper;
import com.app.pizza.product.repository.ProductRepository;
import com.app.pizza.product.specification.ProductSpecification;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;

    public Page<ProductResponseDto> getAllProducts(
            String name,
            Long categoryId,
            Double minPrice,
            Double maxPrice,
            Pageable pageable){
        Specification<Product> spec = Specification.unrestricted();

        if (name != null && !name.isBlank()){
            spec = spec.and(ProductSpecification.hasName(name));
        }
        if (categoryId != null){
            spec = spec.and(ProductSpecification.hasCategoryId(categoryId));
        }
        if (minPrice != null){
            spec = spec.and(ProductSpecification.hasPriceBetween(minPrice, maxPrice));
        }

        Page<Product> products = productRepository.findAll(spec, pageable);

        if (!products.hasContent()){
            log.info("No products found with given filters");
            return Page.empty(pageable);
        }
        log.info("Get all products with filters");
        return products.map(productMapper::buildProductResponse);
    }

    public ProductResponseDto getProductById(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("category not found with id " + id));

        return productMapper.buildProductResponse(product);
    }

    @Transactional
    public ProductResponseDto createProduct(ProductRequestDto dto) {
        Category category = categoryRepository.findById(dto.categoryId())
                .orElseThrow(()-> new RuntimeException("Category not found with id: " + dto.categoryId()));

        Product product = Product.builder()
                .name(dto.name())
                .description(dto.description())
                .price(dto.price())
                .stock(dto.stock())
                .image(dto.image())
                .category(category)
                .build();

        Product saved = productRepository.save(product);
        log.info("Product created with id: {}", saved.getId());

        return productMapper.buildProductResponse(saved);
    }

    @Transactional
    public ProductResponseDto updateProduct(Long id, ProductRequestDto dto){
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found with id: " + id));

        Category category = categoryRepository.findById(dto.categoryId())
                .orElseThrow(()-> new RuntimeException("category not found with id: " + dto.categoryId()));

        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setPrice(dto.price());
        product.setStock(dto.stock());
        product.setImage(dto.image());
        product.setCategory(category);

        Product saved = productRepository.save(product);
        log.info("Product updated with id: {}", saved.getId());

        return productMapper.buildProductResponse(saved);

    }


}
