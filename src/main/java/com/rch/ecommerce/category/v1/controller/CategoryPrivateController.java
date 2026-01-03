package com.rch.ecommerce.category.v1.controller;


import com.rch.ecommerce.category.v1.CategoryEntity;
import com.rch.ecommerce.category.v1.service.ICategoryService;
import com.rch.ecommerce.utilities.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/private/category")
public class CategoryPrivateController {

    private final ICategoryService iCategoryService;


    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryEntity>>> findAll(){
        return new ResponseEntity<>(iCategoryService.findAll(),HttpStatus.OK);
    }


}
