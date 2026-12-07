package com.kia.jobhubapi.job.entity;

import com.kia.jobhubapi.common.entity.BaseEntity;
import com.kia.jobhubapi.common.enums.JobStatus;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "Tbl_jobs")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Job extends BaseEntity {

    private String title;

    @Column(length = 3000)
    private String description;

    private String city;

    private Long salary;

    @Enumerated(EnumType.STRING)
    private JobStatus status;


}
