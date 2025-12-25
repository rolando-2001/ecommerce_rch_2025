package com.rch.ecommerce.auth;

import com.rch.ecommerce.auth.request.LoginRequest;
import com.rch.ecommerce.auth.response.LoginResponse;
import com.rch.ecommerce.exceptions.CustomException;
import com.rch.ecommerce.persistence.enums.EResponseStatus;
import com.rch.ecommerce.role.RoleRepository;
import com.rch.ecommerce.user.UserEntity;
import com.rch.ecommerce.user.UserRepository;
import com.rch.ecommerce.utilities.JwtUtility;
import com.rch.ecommerce.utilities.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements IAuthService{
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;



    private final JwtUtility jwtUtility;

    @Override
    public ApiResponse<LoginResponse> login(LoginRequest loginRequest) throws Exception {
        UserEntity user = userRepository.findByEmail(loginRequest.getEmail());
        if (user == null) throw CustomException.badRequest("El correo o la contraseña son incorrectos");
        if(!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw CustomException.badRequest("El correo o la contraseña son incorrectos");
        }
        String accessToken = jwtUtility.generateAccessToken(user.getId());
        String refreshToken = jwtUtility.generateRefreshToken(user.getId());

        return new ApiResponse<>(
                EResponseStatus.SUCCESS,
                "Login successful",
                new LoginResponse(
                        user,
                        accessToken,
                        refreshToken
                )
        );
    }

    @Override
    public ApiResponse<LoginResponse> refreshToken(String refreshToken) throws Exception {
        Long userId = jwtUtility.getUserIdFromJWT(refreshToken);
        if (userId == null) throw CustomException.badRequest("El refresh token es incorrecto");
        String accessToken = jwtUtility.generateAccessToken(userId);
        String newRefreshToken = jwtUtility.generateRefreshToken(userId);
        UserEntity user = userRepository.findById(userId).orElseThrow();

        return new ApiResponse<>(
                EResponseStatus.SUCCESS,
                "",
                new LoginResponse(
                        user,
                        accessToken,
                        newRefreshToken
                )
        );
    }
}
