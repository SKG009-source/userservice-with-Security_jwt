package com.java.microservice.user_service.serviceImpl;


import com.java.microservice.user_service.entity.User;
import com.java.microservice.user_service.exception.ResourceConflictException;
import com.java.microservice.user_service.exception.ResourceNotFoundException;
import com.java.microservice.user_service.payloads.RegisterUserDto;
import com.java.microservice.user_service.payloads.UserDto;
import com.java.microservice.user_service.repository.UserRepository;
import com.java.microservice.user_service.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public UserDto registerNewUser(RegisterUserDto registerUserDto) {

        List<String> errors = new ArrayList<>();

        /* -------- USERNAME CHECK (ONLY IF PROVIDED) -------- */
        if (registerUserDto.getName() != null &&
                !registerUserDto.getName().isBlank()) {

            userRepo.findByName(registerUserDto.getName())
                    .ifPresent(user -> errors.add("Username already exists"));
        }

        /* -------- EMAIL CHECK (ONLY IF PROVIDED) -------- */
        if (registerUserDto.getEmail() != null &&
                !registerUserDto.getEmail().isBlank()) {

            userRepo.findByEmail(registerUserDto.getEmail())
                    .ifPresent(user -> errors.add("Email already exists"));
        }

        /* -------- MOBILE CHECK (ONLY IF PROVIDED) -------- */
        if (registerUserDto.getMobile() != null &&
                !registerUserDto.getMobile().isBlank()) {

            userRepo.findByMobile(registerUserDto.getMobile())
                    .ifPresent(user -> errors.add("Mobile number already exists"));
        }

        /* -------- THROW ERRORS -------- */
        if (!errors.isEmpty()) {
            throw new ResourceConflictException(String.join(", ", errors));
        }

        /* -------- SAVE USER -------- */
        User user = modelMapper.map(registerUserDto, User.class);

        // Optional defaults
        user.setStatus("ACTIVE");
        //user.setRole(Role.USER);

        // If using password encoder
         user.setPassword(passwordEncoder.encode(registerUserDto.getPassword()));

        User savedUser = userRepo.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }


    @Override
    public UserDto loginUser(UserDto userDto) {

        List<String> errors = new ArrayList<>();

        if (userRepo.findByName(userDto.getName()).isPresent()) {
            errors.add("Username already exists");
        }

        if (userRepo.findByEmail(userDto.getEmail()).isPresent()) {
            errors.add("Email already exists");
        }

        if (userRepo.findByMobile(userDto.getMobile()).isPresent()) {
            errors.add("Mobile number already exists");
        }

        if (!errors.isEmpty()) {
            throw new ResourceConflictException(String.join(", ", errors));
        }
        User user = modelMapper.map(userDto, User.class);
        User savedUser = userRepo.save(user);
        return modelMapper.map(user, UserDto.class);
    }


    @Override
    public UserDto updateUser(UserDto userDto, Long userId) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));

        List<String> errors = new ArrayList<>();

        // ---------- UNIQUE VALIDATION (IGNORE CURRENT USER) ----------
        userRepo.findByName(userDto.getName())
                .filter(existing -> !existing.getId().equals(userId))
                .ifPresent(u -> errors.add("Username already exists"));

        userRepo.findByEmail(userDto.getEmail())
                .filter(existing -> !existing.getId().equals(userId))
                .ifPresent(u -> errors.add("Email already exists"));

        userRepo.findByMobile(userDto.getMobile())
                .filter(existing -> !existing.getId().equals(userId))
                .ifPresent(u -> errors.add("Mobile number already exists"));

        if (!errors.isEmpty()) {
            throw new ResourceConflictException(String.join(", ", errors));
        }

        // ---------- UPDATE FIELDS ----------
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setMobile(userDto.getMobile());
        user.setRole(userDto.getRole());
        //user.setStatus(userDto.getStatus());

        // Update password only if provided
        if (userDto.getPassword() != null && !userDto.getPassword().isBlank()) {
            user.setPassword(userDto.getPassword());
            // 👉 Later: encode password here
        }

        User updatedUser = userRepo.save(user);
        return modelMapper.map(updatedUser, UserDto.class);
    }


    @Override
    public UserDto getUserById(Long userId) {

        User user = this.userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", " Id ", userId));

        return this.userToDto(user);
    }

    @Override
    public List<UserDto> getAllUsers() {

        List<User> users = this.userRepo.findAll();
        List<UserDto> userDtos = users.stream().map(user -> this.userToDto(user))
                .collect(Collectors.toList());

        return userDtos;
    }


    @Override
    public void deleteUser(Long userId) {
        User user = this.userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "Id", userId));
        this.userRepo.delete(user);

    }

    public User dtoToUser(UserDto userDto) {
        User user = this.modelMapper.map(userDto, User.class);

        return user;
    }

    public UserDto userToDto(User user) {
        UserDto userDto = this.modelMapper.map(user, UserDto.class);
        return userDto;
    }


}

