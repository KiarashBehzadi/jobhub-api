package com.kia.jobhubapi.exception;

public class JobNotFoundException extends RuntimeException {
    public JobNotFoundException(Long id) {
        super("Job with id " + id + " not found.");
    }
}
