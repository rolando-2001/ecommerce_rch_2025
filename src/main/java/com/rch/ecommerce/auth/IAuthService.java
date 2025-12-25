package com.rch.ecommerce.auth;

import com.rch.ecommerce.auth.request.AuthRequest;
import com.rch.ecommerce.auth.request.LoginRequest;
import com.rch.ecommerce.auth.response.LoginResponse;
import com.rch.ecommerce.utilities.common.ApiResponse;

public interface IAuthService  {
    ApiResponse<LoginResponse> login(LoginRequest loginRequest) throws Exception;
    ApiResponse<LoginResponse> refreshToken(String refreshToken) throws Exception;
    //ApiResponse<Void> register(RegisterRequest registerDto);
    //ApiResponse<UserEntity> revalidateToken();
}
