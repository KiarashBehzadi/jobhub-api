package com.kia.jobhubapi.application.service;

import com.kia.jobhubapi.application.dto.ApplicationRequest;
import com.kia.jobhubapi.application.dto.ApplicationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ApplicationService {


    ApplicationResponse applyForJob(ApplicationRequest request);

    Page<ApplicationResponse> getApplicationByUser(Long userId, Pageable pageable);

    Page<ApplicationResponse> getApplicationByJob(Long jobId, Pageable pageable);

    ApplicationResponse approveApplication(Long applicationId);

    ApplicationResponse rejectApplication(Long applicationId);


}
