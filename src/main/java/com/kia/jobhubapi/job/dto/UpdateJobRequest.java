package com.kia.jobhubapi.job.dto;

public record UpdateJobRequest(
        String title,
        String description,
        String city,
        Long salary
) {
}
