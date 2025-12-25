package com.rch.ecommerce.auth.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.rch.ecommerce.user.UserEntity;

@JsonPropertyOrder({"user", "accessToken","refreshToken"})
public record LoginResponse(UserEntity user,  String accessToken, String refreshToken) { }