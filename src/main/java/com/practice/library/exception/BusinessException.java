package com.practice.library.exception;

// 비즈니스 규칙 위반 시 (예: 대출 불가 도서 대출 시도) → HTTP 400
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}
