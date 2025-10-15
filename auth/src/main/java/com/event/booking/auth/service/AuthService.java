package com.event.booking.auth.service;

import com.event.booking.auth.dto.AuthTokens;
import com.event.booking.auth.dto.RegisterRequestDto;

public interface AuthService {
    /**
     * Registers a new user and returns authentication tokens.
     *
     * @param requestDto the registration request data
     * @return authentication tokens including access and refresh tokens
     */
    AuthTokens registerUser(RegisterRequestDto requestDto);
}
