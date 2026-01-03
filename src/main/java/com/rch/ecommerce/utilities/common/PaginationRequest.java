package com.rch.ecommerce.utilities.common;


import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public class PaginationRequest {

    @NotNull(message = "La página es obligatoria")
    @Min(value = 1, message = "La página debe ser mayor que 0")
    @Max(value = 100, message = "La página debe ser menor que 100")
    protected int page;

    @NotNull(message = "El límite es obligatorio")
    @Min(value = 1, message = "El límite debe ser mayor que 0")
    @Max(value = 100, message = "El límite debe ser menor que 100")
    protected int limit;

}
