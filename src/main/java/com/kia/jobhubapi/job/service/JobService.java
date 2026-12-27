package com.kia.jobhubapi.job.service;

import com.kia.jobhubapi.job.dto.JobRequest;
import com.kia.jobhubapi.job.dto.JobResponse;
import com.kia.jobhubapi.job.dto.UpdateJobRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface JobService {

    JobResponse createJob(JobRequest request);

    JobResponse getJobById(Long id);

    Page<JobResponse> getAllJobs(Pageable pageable);

    JobResponse updateJob(Long id, UpdateJobRequest request);

    JobResponse closeJob(Long id);




}
