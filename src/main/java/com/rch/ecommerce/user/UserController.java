package com.rch.ecommerce.user;

import com.rch.ecommerce.constants.ApiPaths;
import com.rch.ecommerce.utilities.common.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RequiredArgsConstructor
@RestController
@RequestMapping(ApiPaths.ADMIN)
public class UserController {

    private final IUserService userService;

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<UserEntity>>> getAll() {
        return new ResponseEntity<>(userService.findAll(), HttpStatus.OK);
    }









}
