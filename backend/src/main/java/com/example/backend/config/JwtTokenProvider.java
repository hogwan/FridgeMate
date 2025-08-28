package com.example.backend.config;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtTokenProvider {
    //JWT 서명을 위한 비밀 키
    @Value("${spring.security.jwt.secret}")
    private String jwtSecret;

    //토큰 만료 시간(ms 단위)
    @Value("${spring.security.jwt.expiration}")
    private long jwtExpiration;

    //HMAC키를 생성할 때 사용
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    //토큰 생성
    public String generateToken(Authentication authentication){ //로그인 사용자 정보
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpiration);

        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(getSigningKey())
                .compact();
    }

    //사용자 이름으로 토큰 발급
    public String generateToken(String username) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpiration);

        return Jwts.builder()
                    .subject(username)
                    .issuedAt(now)
                    .expiration(expiryDate)
                    .signWith(getSigningKey())
                    .compact();
    }

    //클라이언트로 부터 받은 JWT 토큰에서 username(또는 email) 꺼내기
    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parser() //JWT 파서(해석자) 초기화
                            .verifyWith(getSigningKey()) //시크릿 키로 서명(secret key)와 일치 검증
                            .build() //파서 빌드 -> 파서 객체 실제 생성
                            .parseSignedClaims(token) //토큰 파싱&서명 확인
                            .getPayload(); //JWT의 본문(payload) 즉 Claims 추출
    
        return claims.getSubject(); //사용자 서명 반환
    }

    //토큰 유효성 검증(서명 검증, 만료유무, 형식 부작용)
    public boolean validateToken(String token) {
        try{
            Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
