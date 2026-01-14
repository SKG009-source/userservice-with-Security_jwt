package com.java.microservice.user_service.service;

import com.java.microservice.user_service.payloads.RegisterUserDto;
import com.java.microservice.user_service.payloads.UserDto;

import java.util.List;

public interface UserService {
    UserDto registerNewUser(RegisterUserDto registerUserDto);


    UserDto loginUser(UserDto user);

    UserDto updateUser(UserDto user, Long userId);



    UserDto getUserById(Long userId);



    List<UserDto> getAllUsers();

    void deleteUser(Long userId);

}