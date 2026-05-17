package com.example.validation1.service;

import com.example.validation1.dto.SignupRequestDto;
import com.example.validation1.dto.UserResponseDto;
import com.example.validation1.entity.User;
import com.example.validation1.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponseDto signup(SignupRequestDto requestDto) {

        User user = new User(
                requestDto.getEmail(),
                requestDto.getPassword(),
                requestDto.getNickname()
        );

        User savedUser = userRepository.save(user);

        return new UserResponseDto(savedUser);
    }
}