package com.kia.jobhubapi.user.service;

import com.kia.jobhubapi.user.dto.UserRequest;
import com.kia.jobhubapi.user.dto.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserRequest request);

    UserResponse getUser(Long id);

    Page<UserResponse> getAllUsers(Pageable pageable);

    void deleteUser(Long id);

}

