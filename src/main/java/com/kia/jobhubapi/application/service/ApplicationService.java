package com.kia.jobhubapi.application.service;

import com.kia.jobhubapi.application.dto.ApplicationRequest;
import com.kia.jobhubapi.application.dto.ApplicationResponse;

import java.util.List;

public interface ApplicationService {


    ApplicationResponse applyForJob(ApplicationRequest request);

    List<ApplicationResponse> getApplicationByUser(Long userId);

    List<ApplicationResponse> getApplicationByJob(Long jobId);

    ApplicationResponse approveApplication(Long applicationId);

    ApplicationResponse rejectApplication(Long applicationId);


}
