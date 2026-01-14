package com.java.microservice.user_service.serviceImpl;


import com.java.microservice.user_service.entity.User;
import com.java.microservice.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String loginId)
            throws UsernameNotFoundException {

        User user = loginId.contains("@")
                ? userRepository.findByEmail(loginId)
                .orElseThrow(() -> new UsernameNotFoundException("Email not found"))
                : userRepository.findByMobile(loginId)
                .orElseThrow(() -> new UsernameNotFoundException("Mobile not found"));

        return org.springframework.security.core.userdetails.User
                .withUsername(loginId)
                .password(user.getPassword())
                //.authorities("ROLE_TEMP")
                .accountLocked(!"ACTIVE".equals(user.getStatus()))
                .build();
    }




//        String role = (user.getRole() != null) ? "ROLE_" + user.getRole().name() : "ROLE_USER";
//
//        return org.springframework.security.core.userdetails.User
//                .withUsername(loginId)
//                .password(user.getPassword())
//                .authorities(role)
//                .accountLocked(false)
//                .disabled(false)
//                .build();
    }


