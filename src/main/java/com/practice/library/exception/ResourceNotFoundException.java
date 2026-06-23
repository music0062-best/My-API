package com.practice.library.exception;

// 존재하지 않는 리소스 조회 시 → HTTP 404
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resourceName, Long id) {
        super(resourceName + " not found with id: " + id);
    }
}
