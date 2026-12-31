package com.kia.jobhubapi.user.controller;

import com.kia.jobhubapi.user.dto.UserResponse;
import com.kia.jobhubapi.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "Users", description = "User Management APIs")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get User by Id")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id){

        UserResponse response = userService.getUser(id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }



    @GetMapping
    @Operation(summary = "Get all Users" , description = "Retrieve all users with pagination and sorting")
    public ResponseEntity<Page<UserResponse>> getAllUsers(
            @ParameterObject
            @PageableDefault(
            size = 10,
            sort = "createdAt",
            direction = Sort.Direction.DESC
    ) Pageable pageable) {

      Page<UserResponse> response = userService.getAllUsers(pageable);

      return ResponseEntity
              .status(HttpStatus.OK)
              .body(response);
    }



    @DeleteMapping("/{id}")
    @Operation(summary = "Delete User", description = "Delete user using id")
    @ApiResponses({
            @ApiResponse(responseCode = "404", description = "User not found."),
            @ApiResponse(responseCode = "204", description = "User deleted successfully.")
    })
    public ResponseEntity<Void> deleteUser(@PathVariable  Long id){

        userService.deleteUser(id);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }


}
