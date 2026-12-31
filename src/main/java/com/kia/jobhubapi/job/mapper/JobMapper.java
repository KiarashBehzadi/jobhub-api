package com.kia.jobhubapi.job.mapper;

import com.kia.jobhubapi.common.enums.JobStatus;
import com.kia.jobhubapi.job.dto.JobRequest;
import com.kia.jobhubapi.job.dto.JobResponse;
import com.kia.jobhubapi.job.dto.UpdateJobRequest;
import com.kia.jobhubapi.job.entity.Job;

public final class JobMapper {

    // Maps Job Entity to JobResponse DTO
    public static JobResponse toJobResponse(Job job){
        return new JobResponse(
                job.getId(),
                job.getTitle(),
                job.getDescription(),
                job.getCity(),
                job.getSalary(),
                job.getStatus()
        );
    }

    // Maps JobRequest DTO to Job Entity
    public static Job toJobEntity(JobRequest request){
        Job job = new Job();

        job.setTitle(request.title());
        job.setDescription(request.description());
        job.setCity(request.city());
        job.setSalary(request.salary());
        job.setStatus(JobStatus.OPEN);

        return job;
    }


    // Updates Job Entity
    public static void updateJobEntity(Job job, UpdateJobRequest request){

        if (request.title() != null) {
            job.setTitle(request.title());
        }

        if (request.description() != null) {
            job.setDescription(request.description());
        }

        if (request.city() != null) {
            job.setCity(request.city());
        }

        if (request.salary() != null) {
            job.setSalary(request.salary());
        }

    }


}
