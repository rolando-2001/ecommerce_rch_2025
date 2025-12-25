package com.rch.ecommerce.utilities.validator;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import com.rch.ecommerce.utilities.annotations.NotNullAndNotEmpty;

public class NotNullAndEmptyValidator implements ConstraintValidator<NotNullAndNotEmpty, Object> {
    @Override
    public void initialize(NotNullAndNotEmpty constraintAnnotation) {}

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        return value != null && !value.toString().isEmpty();
    }

}
