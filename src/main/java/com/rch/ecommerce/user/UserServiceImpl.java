package com.rch.ecommerce.user;

import com.rch.ecommerce.persistence.enums.EResponseStatus;
import com.rch.ecommerce.utilities.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;

    @Override
    public ApiResponse<List<UserEntity>> findAll() {
        return new ApiResponse<>(
                EResponseStatus.SUCCESS,
                "Users found",
                userRepository.findAll()
        );
    }


}
