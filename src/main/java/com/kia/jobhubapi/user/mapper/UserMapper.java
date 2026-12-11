package com.kia.jobhubapi.user.mapper;

import com.kia.jobhubapi.user.dto.UserRequest;
import com.kia.jobhubapi.user.dto.UserResponse;
import com.kia.jobhubapi.user.entity.User;

public final class UserMapper {


    // Maps User Entity to  UserResponse DTO
    public static UserResponse toUserResponse(User user){
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole()
        );
    }

    // Maps  UserRequest DTO to User Entity
    public static User toUserEntity(UserRequest request){
        return new User(
                request.fullName(),
                request.email(),
                request.password(),
                request.role()
        );
    }



}
