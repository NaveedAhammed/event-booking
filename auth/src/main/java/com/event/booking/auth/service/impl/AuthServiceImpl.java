package com.event.booking.auth.service.impl;

import com.event.booking.auth.dto.AuthTokens;
import com.event.booking.auth.dto.RegisterRequestDto;
import com.event.booking.auth.entity.AuthUser;
import com.event.booking.auth.exception.UserAlreadyExistsException;
import com.event.booking.auth.mapper.AuthMapper;
import com.event.booking.auth.repository.AuthUserRepository;
import com.event.booking.auth.service.AuthService;
import com.event.booking.auth.service.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthUserRepository authUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public AuthTokens registerUser(RegisterRequestDto requestDto) {
        if (authUserRepository.existsByEmail(requestDto.getEmail())) {
            log.error("Email already exists: {}", requestDto.getEmail());
            throw new UserAlreadyExistsException("User with email: " + requestDto.getEmail() + " already exists");
        }

        if (authUserRepository.existsByUsername(requestDto.getUsername())) {
            log.error("Username already exists: {}", requestDto.getUsername());
            throw new UserAlreadyExistsException("User with username: " + requestDto.getUsername() + " already exists");
        }

        AuthUser authUser = AuthMapper.toAuthUser(requestDto);
        authUser.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        authUser = authUserRepository.save(authUser);

        String accessToken = jwtService.generateToken(authUser, false);
        String refreshToken = jwtService.generateToken(authUser, true);

        return AuthTokens.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
}
