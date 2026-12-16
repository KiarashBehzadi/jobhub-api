package com.kia.jobhubapi.application.exception;

public class ApplicationAlreadyExistsException extends RuntimeException {
    public ApplicationAlreadyExistsException() {
        super("Application already exists.");
    }
}
