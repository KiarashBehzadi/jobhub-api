package com.kia.jobhubapi.job.controller;

import com.kia.jobhubapi.job.dto.JobRequest;
import com.kia.jobhubapi.job.dto.JobResponse;
import com.kia.jobhubapi.job.dto.UpdateJobRequest;
import com.kia.jobhubapi.job.service.JobService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/jobs")
@Tag(name = "Jobs", description = "Job Management APIs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }


    @PostMapping
    @Operation(summary = "Create Job")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Job created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid job data")
    })
    public ResponseEntity<JobResponse> createJob(@RequestBody JobRequest request){

        JobResponse response = jobService.createJob(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Get Job by id", description = "Retrieves a job  by its id.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Job retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Job not found")
    })
    public ResponseEntity<JobResponse> getJobById(@PathVariable Long id){

        JobResponse response = jobService.getJobById(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }


    @GetMapping
    @Operation(summary = "Get all jobs", description = "Retrieve all jobs with pagination and sorting")
    public ResponseEntity<Page<JobResponse>> getAllJobs(
            @ParameterObject
            @PageableDefault(
                    size = 10,
                    sort = "createdAt",
                    direction = Sort.Direction.DESC
            ) Pageable pageable){

        Page<JobResponse> responses = jobService.getAllJobs(pageable);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(responses);
    }


    @PatchMapping("/{id}")
    @Operation(summary = "Update Job")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Job updated successfully"),
            @ApiResponse(responseCode = "404", description = "Job not found"),
            @ApiResponse(responseCode = "400", description = "Invalid job data")
    })
    public ResponseEntity<JobResponse> updateJob(
            @PathVariable Long id, @RequestBody UpdateJobRequest request){

        JobResponse response = jobService.updateJob(id, request);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }


    @PatchMapping("/{id}/close")
    @Operation(summary = "Close Job")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Job closed successfully"),
            @ApiResponse(responseCode = "404", description = "Job not found"),
            @ApiResponse(responseCode = "400", description = "Job is already closed")
    })
    public ResponseEntity<JobResponse> closeJob(@PathVariable Long id) {

        JobResponse response = jobService.closeJob(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }





}





