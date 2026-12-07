package com.kia.jobhubapi.user.entity;

import com.kia.jobhubapi.common.entity.BaseEntity;
import com.kia.jobhubapi.common.enums.Role;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Tbl_users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User extends BaseEntity {

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

}
