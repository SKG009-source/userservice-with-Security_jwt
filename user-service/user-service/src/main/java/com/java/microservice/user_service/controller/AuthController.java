package com.java.microservice.user_service.controller;


import com.java.microservice.user_service.payloads.AuthRequest;
import com.java.microservice.user_service.payloads.AuthResponse;
import com.java.microservice.user_service.utils.JWTUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTUtil jwtUtil;

    @PostMapping("/authenticate")
    public AuthResponse generateToken(@Valid @RequestBody AuthRequest authRequest) {

        try {
            // Debug logging (remove in production)
            System.out.println("LoginId received: " + authRequest.getLoginId());
            System.out.println("Password received"+authRequest.getPassword());

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getLoginId(),
                            authRequest.getPassword()
                    )
            );

            //return jwtUtil.generateToken(authRequest.getLoginId());
            return  new AuthResponse(jwtUtil.generateToken(authRequest.getLoginId()),
                    jwtUtil.generateToken(authRequest.getLoginId()),authRequest.getLoginId(),
                    null);

        } catch (Exception e) {
            System.out.println("Authentication failed for loginId: "
                    + authRequest.getLoginId());
            throw new RuntimeException("Invalid email/mobile or password");
        }
    }
}
