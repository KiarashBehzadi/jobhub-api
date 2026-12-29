package com.kia.jobhubapi.application.entity;

import com.kia.jobhubapi.common.entity.BaseEntity;
import com.kia.jobhubapi.common.enums.ApplicationStatus;
import com.kia.jobhubapi.job.entity.Job;
import com.kia.jobhubapi.user.entity.User;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "Tbl_application",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_application_user_job",
                columnNames = {"user_id", "job_id"}))
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Application extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApplicationStatus status;

}
