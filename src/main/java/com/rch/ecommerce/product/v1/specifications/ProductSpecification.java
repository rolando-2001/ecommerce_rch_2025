package com.rch.ecommerce.product.v1.specifications;

import com.rch.ecommerce.persistence.enums.EStatus;
import com.rch.ecommerce.product.v1.ProductEntity;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public class ProductSpecification {

    public static Specification<ProductEntity> idCategoryIn(List<Long> categoriesId) {
        return (root, query, criteriaBuilder) -> {
            if (categoriesId == null) return criteriaBuilder.conjunction();
            return root.get("categories").get("id").in(categoriesId);
        };
    }

    public static Specification<ProductEntity>  idNotEqual(Long id) {
        return (root, query, criteriaBuilder) -> {
            if (id == null) return criteriaBuilder.conjunction();
            return criteriaBuilder.notEqual(root.get("id"), id);
        };
    }
    public static Specification<ProductEntity> priceBetween(Integer min, Integer max) {
        return (root, query, criteriaBuilder) -> {
            if (min == null && max == null) return criteriaBuilder.conjunction();
            if (min == null) return criteriaBuilder.lessThanOrEqualTo(root.get("price"), max);
            if (max == null) return criteriaBuilder.greaterThanOrEqualTo(root.get("price"), min);
            return criteriaBuilder.between(root.get("price"), min, max);
        };
    }

    public static Specification<ProductEntity> nameContaining(String name) {
        return (root, query, criteriaBuilder) -> {
            if (name == null) return criteriaBuilder.conjunction();
            return criteriaBuilder.like(root.get("name"), "%" + name + "%");
        };
    }

    public static Specification<ProductEntity> statusEqual(EStatus status) {
        return (root, query, criteriaBuilder) -> {
            if (status == null) return criteriaBuilder.conjunction();
            return criteriaBuilder.equal(root.get("status"), status);
        };
    }

}
