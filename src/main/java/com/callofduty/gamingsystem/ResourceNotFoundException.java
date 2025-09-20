package com.callofduty.gamingsystem;

public class ResourceNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L; // ✅ Added

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
