package com.event.booking.auth.mapper;

import com.event.booking.auth.dto.RegisterRequestDto;
import com.event.booking.auth.entity.AuthUser;
import com.event.booking.auth.entity.enums.AuthProvider;
import com.event.booking.auth.entity.enums.Role;

public class AuthMapper {
    public static AuthUser toAuthUser(RegisterRequestDto requestDto) {
        return AuthUser.builder()
                .username(requestDto.getUsername())
                .email(requestDto.getEmail())
                .role(Role.fromValue(requestDto.getRole()))
                .authProvider(AuthProvider.LOCAL)
                .build();
    }
}
