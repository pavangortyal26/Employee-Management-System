package com.example.ems.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class EmployeeDTO {
    @NotBlank
    private String name;
    @Email
    private String email;
    @NotBlank
    private String department;
    @Min(0)
    private Double salary;
}
