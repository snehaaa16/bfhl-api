package com.bfhl.api.exception;

import com.bfhl.api.dto.BfhlResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BfhlResponse> handleAllExceptions(Exception ex) {
        BfhlResponse errorResponse = BfhlResponse.builder()
                .isSuccess(false)
                .userId("sneha_06042005")
                .build();
        return ResponseEntity.badRequest().body(errorResponse);
    }
}
