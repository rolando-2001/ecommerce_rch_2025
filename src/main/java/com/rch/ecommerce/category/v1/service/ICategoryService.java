package com.rch.ecommerce.category.v1.service;



import com.rch.ecommerce.category.v1.CategoryEntity;
import com.rch.ecommerce.utilities.common.ApiResponse;

import java.util.List;

public interface ICategoryService {

    ApiResponse<List<CategoryEntity>> findAll();
    ApiResponse<List<CategoryEntity>> findByStatus();

}
