package com.rch.ecommerce.cart.requests;

import com.rch.ecommerce.utilities.RequestValidatorUtility;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class AddToCartRequest {

    @NotNull(message = "ID del producto es requerido")
    @Min(value = 1, message = "El ID del producto debe ser mayor que 0")
    private Long productId;

    @Min(value = 1, message = "La cantidad debe ser mayor que 1")
    @Max(value = 5, message = "La cantidad debe ser menor que 5")
    private Integer quantity;

    public AddToCartRequest(Long productId, Integer quantity) {
        this.productId = productId;
        this.quantity = quantity;

        RequestValidatorUtility.validate(this);
    }

}
