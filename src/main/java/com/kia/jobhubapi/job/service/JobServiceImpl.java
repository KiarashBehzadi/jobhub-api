package com.kia.jobhubapi.job.service;

import com.kia.jobhubapi.common.enums.JobStatus;
import com.kia.jobhubapi.exception.JobNotFoundException;
import com.kia.jobhubapi.job.dto.*;
import com.kia.jobhubapi.job.entity.Job;
import com.kia.jobhubapi.job.mapper.JobMapper;
import com.kia.jobhubapi.job.repository.JobRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class JobServiceImpl implements JobService{

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }


    @Override
    public JobResponse createJob(JobRequest request) {
        Job job = JobMapper.toJobEntity(request);

        Job savedJob = jobRepository.save(job);

        return JobMapper.toJobResponse(savedJob);
    }


    @Override
    public JobResponse getJobById(Long id) {

        Job job = findJobById(id);

        return JobMapper.toJobResponse(job);
    }


    @Override
    public Page<JobResponse> getAllJobs(Pageable pageable) {

        return jobRepository.findAll(pageable)
                .map(JobMapper::toJobResponse);
    }


    @Override
    public JobResponse updateJob(Long id, UpdateJobRequest request) {

        Job job = findJobById(id);

        JobMapper.updateJobEntity(job, request);

        return JobMapper.toJobResponse(job);
    }


    @Override
    public JobResponse closeJob(Long id) {

        Job job = findJobById(id);

        job.setStatus(JobStatus.CLOSED);

        return JobMapper.toJobResponse(job);
    }


    @Override
    @Transactional
    public void deleteJob(Long id) {

        Job job = findJobById(id);

        jobRepository.delete(job);
    }


    private Job findJobById(Long id){
        return  jobRepository.findById(id)
                .orElseThrow(()-> new JobNotFoundException(id));
    }

}
