package com.kia.jobhubapi.application.dto;

import com.kia.jobhubapi.common.enums.JobStatus;

public record ApplicationResponse(
        Long id,
        Long candidateId,
        String candidateName,
        Long jobId,
        String jobTitle,
        JobStatus Status
) {
}
