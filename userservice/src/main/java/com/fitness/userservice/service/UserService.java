package com.fitness.userservice.service;

import com.fitness.userservice.config.UserMapper;
import com.fitness.userservice.dto.RegisterRequest;
import com.fitness.userservice.dto.UserResponse;
import com.fitness.userservice.model.User;
import com.fitness.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserResponse register(RegisterRequest request) {
        User existingUser = userRepository.findByEmail(request.getEmail());

        if(existingUser != null){
            return userMapper.toResponse(existingUser);
        }

        User user = userMapper.toEntity(request);
        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    public UserResponse getUserProfile(String userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("user not found"));
        return userMapper.toResponse(user);
    }

    public Boolean existByUserId(String userId) {
        log.info("Calling User Validation API for userId: {}",userId);
        return userRepository.existsById(userId);
    }
}
