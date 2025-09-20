package com.callofduty.gamingsystem;

public class BusinessException extends RuntimeException {
    private static final long serialVersionUID = 1L; // optional but removes warning

    public BusinessException(String message) {
        super(message);
    }
}
