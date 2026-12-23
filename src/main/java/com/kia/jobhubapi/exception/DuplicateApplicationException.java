package com.kia.jobhubapi.exception;

public class DuplicateApplicationException extends RuntimeException {
    public DuplicateApplicationException() {
        super("User has already applied for this job");
    }
}
