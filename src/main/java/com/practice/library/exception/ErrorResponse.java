package com.practice.library.exception;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

// API 오류 응답의 표준 형식
@Getter
public class ErrorResponse {

    private final int status;
    private final String message;
    private final LocalDateTime timestamp;
    private List<String> errors;  // 유효성 검증 오류 목록

    public ErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponse(int status, String message, List<String> errors) {
        this(status, message);
        this.errors = errors;
    }
}
