package com.kia.jobhubapi.user.service;

import com.kia.jobhubapi.exception.UserNotFoundException;
import com.kia.jobhubapi.user.dto.UserRequest;
import com.kia.jobhubapi.user.dto.UserResponse;
import com.kia.jobhubapi.user.entity.User;
import com.kia.jobhubapi.user.mapper.UserMapper;
import com.kia.jobhubapi.user.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    @Transactional
    public UserResponse createUser(UserRequest request) {

        User user = UserMapper.toUserEntity(request);

        User savedUser = userRepository.save(user);

        return UserMapper.toUserResponse(savedUser);
    }



    @Override
    public UserResponse getUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException(id));

        return UserMapper.toUserResponse(user);

    }


    @Override
    public Page<UserResponse> getAllUsers(Pageable pageable) {

        return userRepository.findAll(pageable)
                .map(UserMapper::toUserResponse);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(()-> new UserNotFoundException(id));

        userRepository.delete(user);
    }


}
