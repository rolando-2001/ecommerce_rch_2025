package com.rch.ecommerce.cart;


import com.rch.ecommerce.cart.requests.AddToCartRequest;
import com.rch.ecommerce.utilities.common.ApiResponse;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/cart-product")
public class CartController {



    private final ICartService cartService;


    @PostMapping("/add")
    public ResponseEntity<ApiResponse<CartItemEntity>> addOneToCart(@RequestBody AddToCartRequest addToCartRequest){
        return new ResponseEntity<>(cartService.addOneToCart(addToCartRequest.getProductId()), HttpStatus.OK);
    }


}
