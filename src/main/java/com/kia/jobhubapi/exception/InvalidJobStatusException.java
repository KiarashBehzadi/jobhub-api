package com.kia.jobhubapi.exception;

public class InvalidJobStatusException extends RuntimeException {
    public InvalidJobStatusException(String message) {
        super(message);
    }
}
