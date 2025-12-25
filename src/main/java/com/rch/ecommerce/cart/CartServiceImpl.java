package com.rch.ecommerce.cart;

import com.rch.ecommerce.security.UserAuthenticationService;
import com.rch.ecommerce.user.UserEntity;
import com.rch.ecommerce.utilities.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@RequiredArgsConstructor
@Service
public class CartServiceImpl implements ICartService{


    private final UserAuthenticationService userAuthenticationService;

    @Override
    public ApiResponse<CartItemEntity> addOneToCart(Long dishId) {
       UserEntity user = userAuthenticationService.find();
       System.out.println(user.getId());
        System.out.println(dishId);
        return null;
    }


}
