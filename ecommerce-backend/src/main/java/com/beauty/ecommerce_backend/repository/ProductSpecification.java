package com.beauty.ecommerce_backend.repository;

import com.beauty.ecommerce_backend.model.Product;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.List;

public class ProductSpecification {

    public static Specification<Product> hasActiveTrue() {
        return (root, query, criteriaBuilder) -> criteriaBuilder.isTrue(root.get("active"));
    }

    public static Specification<Product> hasCategory(String category) {
        return (root, query, criteriaBuilder) -> {
            if (category == null || category.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("category"), category);
        };
    }

    public static Specification<Product> hasBrandIn(List<String> brands) {
        return (root, query, criteriaBuilder) -> {
            if (brands == null || brands.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return root.get("brand").in(brands);
        };
    }

    public static Specification<Product> hasSkinTypeIn(List<String> skinTypes) {
        return (root, query, criteriaBuilder) -> {
            if (skinTypes == null || skinTypes.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            query.distinct(true);
            Join<Product, String> join = root.join("skinType", JoinType.LEFT);
            return join.in(skinTypes);
        };
    }

    public static Specification<Product> hasSkinToneIn(List<String> skinTones) {
        return (root, query, criteriaBuilder) -> {
            if (skinTones == null || skinTones.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            query.distinct(true);
            Join<Product, String> join = root.join("skinTone", JoinType.LEFT);
            return join.in(skinTones);
        };
    }

    public static Specification<Product> priceBetween(BigDecimal minPrice, BigDecimal maxPrice) {
        return (root, query, criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.conjunction();
            if (minPrice != null) {
                predicate = criteriaBuilder.and(predicate, criteriaBuilder.greaterThanOrEqualTo(root.get("price"), minPrice));
            }
            if (maxPrice != null) {
                predicate = criteriaBuilder.and(predicate, criteriaBuilder.lessThanOrEqualTo(root.get("price"), maxPrice));
            }
            return predicate;
        };
    }

    public static Specification<Product> matchesQuery(String queryText) {
        return (root, query, criteriaBuilder) -> {
            if (queryText == null || queryText.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            String value = "%" + queryText.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), value),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("description")), value),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("brand")), value),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("slug")), value)
            );
        };
    }
}
