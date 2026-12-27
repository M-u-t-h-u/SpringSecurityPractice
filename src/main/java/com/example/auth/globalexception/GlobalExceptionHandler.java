package com.example.auth.globalexception;

import com.example.auth.classexception.IncidentException;
import com.example.auth.dto.ErrorResponseProjection;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IncidentException.class)
    public ResponseEntity<ErrorResponseProjection> handleIncidentException(
            IncidentException ex) {

        ErrorResponseProjection errorResponse =
                new ErrorResponseProjection(false, ex.getMessage());

        return ResponseEntity.status(ex.getHttpStatus()).body(errorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseProjection> handleValidationException(
            MethodArgumentNotValidException ex) {

        ErrorResponseProjection errorResponse =
                new ErrorResponseProjection(
                        false,
                        "Invalid request data"
                );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(errorResponse);
    }
}