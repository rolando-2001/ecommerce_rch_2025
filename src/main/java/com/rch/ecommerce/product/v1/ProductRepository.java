package com.rch.ecommerce.product.v1;


import com.rch.ecommerce.persistence.enums.EStatus;
import com.rch.ecommerce.utilities.common.ApiResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long>, JpaSpecificationExecutor<ProductEntity> {




    Page<ProductEntity> findByCategories_IdAndCategories_StatusAndStatus(
            Long categoryId,
            EStatus categoryStatus,
            EStatus productStatus,
            Pageable pageable
    );


}
