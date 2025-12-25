package com.rch.ecommerce.auth.request;

import com.rch.ecommerce.utilities.RequestValidatorUtility;

public class LoginRequest extends AuthRequest {
    public LoginRequest(String email, String password) {
        super(email, password);

        RequestValidatorUtility.validate(this);
    }
}