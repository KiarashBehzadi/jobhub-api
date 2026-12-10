package com.kia.jobhubapi.application.dto;

public record ApplicationRequest(
        Long candidateId,
        Long jobId
) {
}
