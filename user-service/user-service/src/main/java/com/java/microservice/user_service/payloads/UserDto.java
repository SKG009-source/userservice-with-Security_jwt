package com.java.microservice.user_service.payloads;



import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@NoArgsConstructor
@Setter
@Getter
public class UserDto {

    private Long id;

    /* -------- NAME -------- */
    @NotEmpty
    @Size(min = 4, message = "Username must be min of 4 characters !!")
    private String name;

    /* -------- EMAIL -------- */
    @Email(message = "Email address is not valid !!")
    @NotEmpty(message = "Email is required !!")
    private String email;

    /* -------- MOBILE -------- */
    @NotEmpty(message = "Mobile number is required !!")
    @Size(min = 10, max = 10, message = "Mobile number must be 10 digits !!")
    private String mobile;

    /* -------- PASSWORD -------- */
    @NotEmpty(message = "Password is required !!")
    @Size(min = 3, max = 10, message = "Password must be min of 3 chars and max of 10 chars !!")
    private String password;

    /* -------- ROLE -------- */
    @NotNull(message = "Role is required !!")
    private Role role;

    /* -------- STATUS -------- */
    @NotNull(message = "Status is required !!")
    private Status status;

    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }



    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
