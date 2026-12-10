package com.kia.jobhubapi.job.dto;

public record JobRequest(
        String title,
        String description,
        String city,
        String salary

) {
}
