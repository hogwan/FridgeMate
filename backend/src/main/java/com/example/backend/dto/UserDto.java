package com.example.backend.dto;

import com.example.backend.domain.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
//DTO+DAO
public class UserDto {
    
    //회원가입
    @Data //@Getter, @Setter, @ToSTring, @EqualsAndHashCode, @RequiredArgsConstructor
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SignUpRequest{
        private String username;
        private String email;
        private String password;
    }
    
    //로그인 요청
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LoginRequest{
        private String username;
        private String password;
    }
    
    //로그인 응답
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LoginResponse {
        private String token;
        private String username;
        private String email;
    }
    
    //회원상세 조회
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserResponse{
        private Long id;
        private String username;
        private String email;
        private LocalDateTime createdAt;

        public static UserResponse from(User user){
            return UserResponse.builder()
                                .id(user.getId())
                                .username(user.getUsername())
                                .email(user.getEmail())
                                .createdAt(user.getCreatedAt())
                                .build();
        }
    }

    //마이 페이지 정보 수정
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UpdateRequest {
        private String email;
        private String password;
    }
} 
