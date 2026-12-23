package com.kia.jobhubapi.exception;

public class JobClosedException extends RuntimeException {
    public JobClosedException(Long jobId) {
        super("Job with id " + jobId + " is closed.");
    }
}
