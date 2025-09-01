package com.example.ems.dto;

import lombok.*;
import javax.validation.constraints.NotBlank;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RegisterUserDTO {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    // role can be ADMIN / MANAGER / EMPLOYEE (without ROLE_ prefix)
    @NotBlank
    private String role;
}
