package com.rch.ecommerce.category.v1.service;


import com.rch.ecommerce.category.v1.CategoryEntity;
import com.rch.ecommerce.category.v1.CategoryRepository;
import com.rch.ecommerce.persistence.enums.EResponseStatus;
import com.rch.ecommerce.persistence.enums.EStatus;
import com.rch.ecommerce.utilities.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoryServiceImpl implements ICategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public ApiResponse<List<CategoryEntity>> findAll() {
        return new ApiResponse<>(EResponseStatus.SUCCESS,"",categoryRepository.findAll());
    }

    @Override
    public ApiResponse<List<CategoryEntity>> findByStatus() {
        List<CategoryEntity> categoryEntityList = categoryRepository.findByStatus(EStatus.PUBLISHED);
        return new ApiResponse<>(EResponseStatus.SUCCESS,"",categoryEntityList);
    }
}
