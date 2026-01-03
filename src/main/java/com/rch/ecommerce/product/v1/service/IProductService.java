package com.rch.ecommerce.product.v1.service;


import com.rch.ecommerce.product.v1.ProductEntity;
import com.rch.ecommerce.product.v1.request.FindProductRequest;
import com.rch.ecommerce.utilities.common.ApiResponse;
import com.rch.ecommerce.utilities.common.PagedResponse;

import java.util.List;

public interface IProductService {



    ApiResponse<PagedResponse<List<ProductEntity>>> findAllPaginated(FindProductRequest findProductRequest);

}
