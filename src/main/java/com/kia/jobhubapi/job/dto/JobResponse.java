package com.kia.jobhubapi.job.dto;

import com.kia.jobhubapi.common.enums.JobStatus;

public record JobResponse(
        Long id,
        String title,
        String description,
        String city,
        Long salary,
        JobStatus status
) {
}
