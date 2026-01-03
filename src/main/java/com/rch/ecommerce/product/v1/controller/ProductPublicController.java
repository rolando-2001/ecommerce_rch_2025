package com.rch.ecommerce.product.v1.controller;


import com.rch.ecommerce.product.v1.ProductEntity;
import com.rch.ecommerce.product.v1.request.FindProductRequest;
import com.rch.ecommerce.product.v1.service.IProductService;
import com.rch.ecommerce.utilities.common.ApiResponse;
import com.rch.ecommerce.utilities.common.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/v1/public/products")
public class ProductPublicController {

   private  final IProductService productService;

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<List<ProductEntity>>>> findAllPaginated(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer limit,
            @RequestParam(required = false) List<Long> idCategory,
            @RequestParam(required = false) Integer min,
            @RequestParam(required = false) Integer max,
            @RequestParam(required = false) String search
    ){
        FindProductRequest findProductRequest = new FindProductRequest(page, limit, idCategory, search, min, max);
        System.out.println(findProductRequest.getPage());
        System.out.println(findProductRequest.getLimit());
        System.out.println(findProductRequest.getIdCategory());
        return new ResponseEntity<>(productService.findAllPaginated(findProductRequest), HttpStatus.OK);
    }



}
