package com.kia.jobhubapi.application.dto;

public record ApplicationResponse(
        Long id,
        Long candidateId,
        Long jobId,
        String Status
) {
}
