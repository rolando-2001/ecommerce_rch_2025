package com.rch.ecommerce.product.v1.request;


import com.rch.ecommerce.utilities.RequestValidatorUtility;
import com.rch.ecommerce.utilities.common.PaginationRequest;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@NoArgsConstructor
public class FindProductRequest extends PaginationRequest {



    private List<
            @Min(value = 1, message = "El ID de la categoría debe ser mayor que 0")
            @Digits(integer = 10, fraction = 0, message = "El ID de la categoría debe ser un número entero")
            Long
            > idCategory;

    @Size(min = 3, message = "La búsqueda debe tener al menos 3 caracteres")
    private String search;


    @Min(value = 0, message = "El valor mínimo debe ser mayor o igual a 0")
    @Max(value = 1000, message = "El valor mínimo debe ser menor o igual a 1000")
    private Integer min;

    @Min(value = 0, message = "El valor máximo debe ser mayor o igual a 0")
    @Max(value = 1000, message = "El valor máximo debe ser menor o igual a 1000")
    private Integer max;

    public FindProductRequest(Integer page, Integer limit, List<Long> idCategory, String search, Integer min, Integer max) {
        super(page,limit);
        this.idCategory = idCategory;
        this.search = search;
        this.min = min;
        this.max = max;
        RequestValidatorUtility.validate(this);
    }





}
