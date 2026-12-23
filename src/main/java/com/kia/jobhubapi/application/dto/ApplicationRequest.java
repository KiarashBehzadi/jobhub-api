package com.kia.jobhubapi.application.dto;

public record ApplicationRequest(
        Long userId,
        Long jobId
) {
}
