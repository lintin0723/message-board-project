package com.example.message_board.Service.Impl;

import com.example.message_board.Dao.UserRepository;
import com.example.message_board.Dto.UserRequest;
import com.example.message_board.Dto.UserResponse;
import com.example.message_board.Entity.User;
import com.example.message_board.Exception.ResourceNotFoundException;
import com.example.message_board.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserResponse createUser(UserRequest userRequest) {
        User user = new User();
        user.setUsername(userRequest.getUsername());
        // 對密碼進行加密
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setEmail(userRequest.getEmail());
        return toResponse(userRepository.save(user));
    }

    @Override
    public void deleteUserById(Integer userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("Cannot delete user with ID " + userId + ": Not found.");
        }
        userRepository.deleteById(userId);
    }

    @Override
    public UserResponse findUserById(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));
        return toResponse(user);
    }

    @Override
    public UserResponse updateUser(Integer userId, UserRequest userRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + userId));

        user.setUsername(userRequest.getUsername());

        // 只有在請求中提供了新密碼時才更新
        if (userRequest.getPassword() != null && !userRequest.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        }

        user.setEmail(userRequest.getEmail());

        return toResponse(userRepository.save(user));
    }

    private UserResponse toResponse(User user){
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail());
    }
}