package com.kia.jobhubapi.job.controller;


import com.kia.jobhubapi.job.dto.JobRequest;
import com.kia.jobhubapi.job.dto.JobResponse;
import com.kia.jobhubapi.job.service.JobService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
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
    @Operation
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Job created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid job data!")
    })
    public ResponseEntity<JobResponse> createJob(@RequestBody JobRequest request){

        JobResponse response = jobService.createJob(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Get Job by id")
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

















}
