package com.rch.ecommerce.security;

import com.rch.ecommerce.exceptions.CustomException;
import com.rch.ecommerce.user.UserEntity;
import com.rch.ecommerce.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserAuthenticationService {
    private final UserRepository userRepository;

    public UserEntity find() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userId = authentication.getName();
        UserEntity user = userRepository.findById(Long.parseLong(userId)).orElse(null);
        if (user == null) throw CustomException.badRequest("User not found");
        return user;
    }
}
