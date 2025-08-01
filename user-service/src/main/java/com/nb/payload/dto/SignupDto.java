package com.nb.payload.dto;

import com.nb.domain.UserRole;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignupDto {
    private String firstName;     // ✅
    private String lastName;      private String email;
    private String password;

    @Size(min = 3, max = 255, message = "Username must be between 3 and 255 characters")
    private String username;
    private UserRole role;
}
