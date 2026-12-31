package com.kia.jobhubapi.job.dto;

import com.kia.jobhubapi.job.entity.Job;
import com.kia.jobhubapi.job.repository.JobRepository;

public record JobRequest(
        String title,
        String description,
        String city,
        Long salary,
        Long employerId


) {
}
