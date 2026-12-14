package com.kia.jobhubapi.job.service;

import com.kia.jobhubapi.job.dto.JobRequest;
import com.kia.jobhubapi.job.dto.JobResponse;
import com.kia.jobhubapi.job.dto.UpdateJobRequest;

import java.util.List;

public interface JobService {

    JobResponse createJob(JobRequest request);

    JobResponse getJobById(Long id);

    List<JobResponse> getAllJobs();

    JobResponse updateJob(Long id, UpdateJobRequest request);

    JobResponse closeJob(Long id);

    void deleteJob(Long id);



}
