package com.kia.jobhubapi.job.dto;

public record JobResponse(
        Long id,
        String title,
        String description,
        String city,
        String salary
) {
}
