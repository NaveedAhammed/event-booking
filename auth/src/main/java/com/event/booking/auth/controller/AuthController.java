package com.event.booking.auth.controller;

import com.event.booking.auth.dto.AuthTokens;
import com.event.booking.auth.dto.RegisterRequestDto;
import com.event.booking.auth.dto.ResponseDto;
import com.event.booking.auth.enums.StatusCode;
import com.event.booking.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth/api/v1")
@Validated
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ResponseDto> register(@Valid @RequestBody RegisterRequestDto requestDto) {
        log.debug("Register request: {}", requestDto);

        AuthTokens authTokens = authService.registerUser(requestDto);
        ResponseDto responseDto = ResponseDto.builder()
                .timestamp(LocalDateTime.now())
                .message("User registered successfully")
                .statusCode(StatusCode.USER_REGISTERED_SUCCESSFULLY)
                .data(Map.of("accessToken", authTokens.getAccessToken()))
                .build();

        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }
}
