package com.java.microservice.user_service.payloads;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
public class RegisterUserDto {

    //@NotEmpty(message = "Username is required !!")
    @Size(min = 4, message = "Username must be min of 4 characters !!")
    private String name;

    /* -------- EMAIL -------- */
    @Email(message = "Email address is not valid !!")
    private String email;   // optional

    /* -------- MOBILE -------- */
    @Pattern(
            regexp = "^\\+91[6-9][0-9]{9}$",
            message = "Mobile number must be in format +91XXXXXXXXXX"
    )

    private String mobile;  // optional

    /* -------- PASSWORD -------- */
    @NotEmpty(message = "Password is required !!")
    @Size(min = 3, max = 10,
            message = "Password must be min of 3 chars and max of 10 chars !!")
    private String password;

    /* -------- CUSTOM CROSS-FIELD VALIDATION -------- */
    @AssertTrue(message = "Either Email or Mobile number must be provided")
    public boolean isEmailOrMobilePresent() {
        return (email != null && !email.isBlank())
                || (mobile != null && !mobile.isBlank());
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}