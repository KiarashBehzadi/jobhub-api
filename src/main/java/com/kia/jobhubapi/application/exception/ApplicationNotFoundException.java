package com.kia.jobhubapi.application.exception;

public class ApplicationNotFoundException extends RuntimeException {
    public ApplicationNotFoundException(Long id) {
        super("Application with id " + id + " not found.");
    }
}
