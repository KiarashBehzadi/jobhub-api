package com.kia.jobhubapi.exception;

public class ApplicationAlreadyExistsException extends RuntimeException {
    public ApplicationAlreadyExistsException() {
        super("Application already exists.");
    }
}
