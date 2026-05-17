package com.example.validation1.controller;

import com.example.validation1.dto.SignupRequestDto;
import com.example.validation1.dto.UserResponseDto;
import com.example.validation1.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto signup(
            @Valid @RequestBody SignupRequestDto requestDto
    ) {
        return userService.signup(requestDto);
    }
}