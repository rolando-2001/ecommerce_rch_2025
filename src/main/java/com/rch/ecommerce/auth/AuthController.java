package com.rch.ecommerce.auth;


import com.rch.ecommerce.auth.request.LoginRequest;
import com.rch.ecommerce.auth.response.LoginResponse;
import com.rch.ecommerce.constants.ApiPaths;
import com.rch.ecommerce.constants.EnvConst;
import com.rch.ecommerce.exceptions.CustomException;
import com.rch.ecommerce.user.UserEntity;
import com.rch.ecommerce.utilities.common.ApiResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final IAuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @RequestBody LoginRequest loginRequest,
            HttpServletResponse response) throws Exception {

        ApiResponse<LoginResponse> result = authService.login(loginRequest);

        setTokenCookies(
                response,
                result.data().accessToken(),
                result.data().refreshToken()
        );

        return ResponseEntity.ok(result);
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<ApiResponse<LoginResponse>> refreshToken(
            HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String refreshToken = extractRefreshToken(request);

        ApiResponse<LoginResponse> result = authService.refreshToken(refreshToken);

        setTokenCookies(
                response,
                result.data().accessToken(),
                result.data().refreshToken()
        );

        return ResponseEntity.ok(result);
    }


    private void setTokenCookies(HttpServletResponse response, String accessToken, String refreshToken) {


        response.setHeader("Set-Cookie",
                EnvConst.TOKEN_COOKIE_NAME + "=" + accessToken +
                        "; HttpOnly; Secure; Path=/; Max-Age=900; SameSite=Lax");


        response.addHeader("Set-Cookie",
                EnvConst.REFRESH_TOKEN_COOKIE_NAME + "=" + refreshToken +
                        "; HttpOnly; Secure; Path=/; Max-Age=" + (7 * 24 * 60 * 60) + "; SameSite=Lax");
    }

    private String extractRefreshToken(HttpServletRequest request) {


        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7);
        }


        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if (EnvConst.REFRESH_TOKEN_COOKIE_NAME.equals(cookie.getName())) {
                    var token = cookie.getValue();
                    System.out.println("desdee refrehs----------------"+token);
                    return cookie.getValue();
                }
            }
        }

        throw CustomException.unauthorized("Refresh Token requerido");
    }
}
