package org.example.security3.service;

import org.example.security3.dto.RegisterUserRequest;
import org.example.security3.dto.UserResponse;
import org.example.security3.entity.UsersData;
import org.example.security3.repository.UserJpaRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserJpaRepository userDetailsRepository;
    private final PasswordEncoder passwordEncoder;
    public UserService(UserJpaRepository userDetailsRepository, PasswordEncoder passwordEncoder) {
        this.userDetailsRepository = userDetailsRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse registerUser(RegisterUserRequest registerUserRequest){
        if(userDetailsRepository.findByUsername(registerUserRequest.getUsername()).isPresent()){
            throw new RuntimeException("User Already Exist");
        }
        UsersData users = new UsersData();
        users.setUsername(registerUserRequest.getUsername());
        users.setRole("ROLE_" + registerUserRequest.getRole().name());
        users.setPassword(passwordEncoder.encode(registerUserRequest.getPassword()));
        UsersData savedUser = userDetailsRepository.save(users);
        return new UserResponse(savedUser.getId(), savedUser.getUsername(), savedUser.getRole());
    }
}