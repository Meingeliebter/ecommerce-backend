package com.beauty.ecommerce_backend.service;

import com.beauty.ecommerce_backend.dto.ProductFilterRequest;
import com.beauty.ecommerce_backend.model.Product;
import com.beauty.ecommerce_backend.repository.ProductRepository;
import com.beauty.ecommerce_backend.repository.ProductSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public List<Product> getAllProducts() {
        return productRepository.findByActiveTrue();
    }

    public List<Product> filterProducts(ProductFilterRequest filters) {
        Specification<Product> spec = Specification.where(ProductSpecification.hasActiveTrue())
                .and(ProductSpecification.hasCategory(filters.getCategory()))
                .and(ProductSpecification.hasBrandIn(filters.getBrand()))
                .and(ProductSpecification.hasSkinTypeIn(filters.getSkinType()))
                .and(ProductSpecification.hasSkinToneIn(filters.getSkinTone()))
                .and(ProductSpecification.priceBetween(filters.getMinPrice(), filters.getMaxPrice()))
                .and(ProductSpecification.matchesQuery(filters.getQ()));

        return productRepository.findAll(spec);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + id));
    }

    public Product getProductBySlug(String slug) {
        return productRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + slug));
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);
        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        product.setStock(productDetails.getStock());
        product.setImageUrl(productDetails.getImageUrl());
        product.setActive(productDetails.getActive());
        product.setBrand(productDetails.getBrand());
        product.setCategory(productDetails.getCategory());
        product.setSlug(productDetails.getSlug());
        product.setSkinType(productDetails.getSkinType());
        product.setSkinTone(productDetails.getSkinTone());
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        product.setActive(false); // Borrado lógico
        productRepository.save(product);
    }
}


