package com.example.auth.globalexception;

import com.example.auth.classexception.IncidentException;
import com.example.auth.dto.ErrorResponseProjection;
import org.springframework.http.ResponseEntity;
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
}