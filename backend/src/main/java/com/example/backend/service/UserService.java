package com.example.backend.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.dto.UserDto;
import com.example.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

   @Transactional
    public UserDto.UserResponse signUp(UserDto.SignUpRequest request) {
        // 중복 검사
       

        // 비밀번호 암호화
        
    }

    public UserDto.LoginResponse login(UserDto.LoginRequest request) {
        
    }

    public UserDto.UserResponse getUserInfo(String username) {
      
    }

    @Transactional
    public UserDto.UserResponse updateMember(String username, UserDto.UpdateRequest request) {
        
    }
}
