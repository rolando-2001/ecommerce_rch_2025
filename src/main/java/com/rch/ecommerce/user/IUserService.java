package com.rch.ecommerce.user;

import com.rch.ecommerce.utilities.common.ApiResponse;

import java.util.List;

public interface IUserService {
    ApiResponse<List<UserEntity>> findAll();
}
