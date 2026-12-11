package com.kia.jobhubapi.user.service;

import com.kia.jobhubapi.user.dto.UserRequest;
import com.kia.jobhubapi.user.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserRequest request);

    UserResponse getUser(Long id);

    List<UserResponse> getAllUsers();

    void deleteUser(Long id);

}

