package com.example.auth.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SuccessResponseProjection<T> {
    private boolean success;
    private String message;
    private T data;
}

