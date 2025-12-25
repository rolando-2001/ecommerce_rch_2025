package com.rch.ecommerce.cart;

import com.rch.ecommerce.utilities.common.ApiResponse;

public interface ICartService {

    ApiResponse<CartItemEntity> addOneToCart(Long dishId);
}
