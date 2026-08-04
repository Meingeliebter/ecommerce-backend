package com.beauty.ecommerce_backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es requerido")
    @Column(nullable = false)
    private String name;

    private String description;

    @NotNull(message = "El precio es requerido")
    @DecimalMin(value = "0.0", inclusive = false)
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Min(0)
    @Column(nullable = false)
    private Integer stock = 0;

    private String imageUrl;

    private String brand;
    private String category;
    private String slug;
    private String originalPrice;

    @ElementCollection
    @CollectionTable(name = "product_skin_types", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "skin_type")
    private List<String> skinType = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "product_skin_tones", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "skin_tone")
    private List<String> skinTone = new ArrayList<>();

    @Column(nullable = false)
    private Boolean active = true;

}
