package com.kia.jobhubapi.job.service;

import com.kia.jobhubapi.common.enums.JobStatus;
import com.kia.jobhubapi.exception.InvalidJobStatusException;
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
@Transactional(readOnly = true)
public class JobServiceImpl implements JobService{

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }


    @Override
    @Transactional
    public JobResponse createJob(JobRequest request) {

        Job job = JobMapper.toJobEntity(request);

        job.setStatus(JobStatus.OPEN);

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
    @Transactional
    public JobResponse updateJob(Long id, UpdateJobRequest request) {

        Job job = findJobById(id);

        // Validate job status- Closed jobs cannot be updated
        validateJobIsOpen(job);

        JobMapper.updateJobEntity(job, request);

        return JobMapper.toJobResponse(job);
    }


    @Override
    @Transactional
    public JobResponse closeJob(Long id) {

        Job job = findJobById(id);

        // Validate job status- closed jobs cannot be closed
        validateJobIsOpen(job);

        // update job status
        job.setStatus(JobStatus.CLOSED);

        return JobMapper.toJobResponse(job);
    }




    private Job findJobById(Long id){
        return  jobRepository.findById(id)
                .orElseThrow(()-> new JobNotFoundException(id));
    }

    private void validateJobIsOpen(Job job){
        if (job.getStatus() != JobStatus.OPEN){
            throw new InvalidJobStatusException("Closed Jobs cannot be modified!");
        }

    }


}
