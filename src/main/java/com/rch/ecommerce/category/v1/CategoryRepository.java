package com.rch.ecommerce.category.v1;

import com.rch.ecommerce.persistence.enums.EStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {

    List<CategoryEntity> findByStatus(EStatus status);



}
