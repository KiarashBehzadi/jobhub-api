package com.kia.jobhubapi.application.mapper;

import com.kia.jobhubapi.application.dto.ApplicationResponse;
import com.kia.jobhubapi.application.entity.Application;

public final class ApplicationMapper {


    // Maps Application Entity to ApplicationResponse DTO
    public static ApplicationResponse toAppResponse(Application application){
        return new ApplicationResponse(
                application.getId(),
                application.getCandidate().getId(),
                application.getCandidate().getFullName(),
                application.getJob().getId(),
                application.getJob().getTitle(),
                application.getJob().getStatus()
        );
    }



}
