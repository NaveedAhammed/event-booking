package com.event.booking.auth.dto;

import com.event.booking.auth.enums.StatusCode;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ResponseDto {
    private LocalDateTime timestamp;
    private String message;
    private Object data;
    private StatusCode statusCode;
}
