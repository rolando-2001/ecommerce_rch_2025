package com.rch.ecommerce.utilities.annotations;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.lang.annotation.*;
import com.rch.ecommerce.utilities.validator.NotNullAndEmptyValidator;
@NotNull(message = "El campo es obligatorio")
@NotEmpty(message = "El campo es obligatorio")
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = NotNullAndEmptyValidator.class)
@Documented
public @interface NotNullAndNotEmpty {

    String message() default "El campo es obligatorio";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
