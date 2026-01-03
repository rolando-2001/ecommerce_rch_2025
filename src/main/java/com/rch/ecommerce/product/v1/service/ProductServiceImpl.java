package com.rch.ecommerce.product.v1.service;

import com.rch.ecommerce.persistence.enums.EResponseStatus;
import com.rch.ecommerce.persistence.enums.EStatus;
import com.rch.ecommerce.product.v1.ProductEntity;
import com.rch.ecommerce.product.v1.ProductRepository;
import com.rch.ecommerce.product.v1.request.FindProductRequest;
import com.rch.ecommerce.product.v1.specifications.ProductSpecification;
import com.rch.ecommerce.utilities.common.ApiResponse;
import com.rch.ecommerce.utilities.common.PagedResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;


import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements IProductService{


   private final ProductRepository productRepository;






    @Override
    public ApiResponse<PagedResponse<List<ProductEntity>>> findAllPaginated(FindProductRequest findProductRequest) {
        //System.out.println();
        Pageable pageable = PageRequest.of(findProductRequest.getPage() - 1, findProductRequest.getLimit());
        Page<ProductEntity> products = applySpecsAndPagination(pageable, findProductRequest);
        int total = (int) products.getTotalElements();

        return new ApiResponse<>(
                EResponseStatus.SUCCESS,
                "All dishes paginated",
                new PagedResponse<>(
                        products.getContent(),
                        findProductRequest.getPage(),
                        products.getTotalPages(),
                        findProductRequest.getLimit(),
                        total,
                        products.hasNext() ? "/api/dish?page=" + (findProductRequest.getPage() + 1) + "&limit=" + findProductRequest.getLimit() : null,
                        products.hasPrevious() ? "/api/dish?page=" + (findProductRequest.getPage() - 1) + "&limit=" + findProductRequest.getLimit() : null
                )
        );
    }

    private Page<ProductEntity> applySpecsAndPagination(Pageable pageable, FindProductRequest findProductRequest) {
        Specification<ProductEntity> spec = Specification.where(
                ProductSpecification.statusEqual(EStatus.PUBLISHED)
        ).and(
                ProductSpecification.idCategoryIn(findProductRequest.getIdCategory())
        ).and(
                ProductSpecification.priceBetween(findProductRequest.getMin(), findProductRequest.getMax())
        ).and(
                ProductSpecification.nameContaining(findProductRequest.getSearch())
        );
        return productRepository.findAll(spec, pageable);
    }


}
