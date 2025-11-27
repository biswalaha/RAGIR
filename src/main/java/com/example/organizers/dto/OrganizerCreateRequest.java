package com.example.organizers.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OrganizerCreateRequest {

    @NotBlank
    @Size(max = 150)
    private String name;

    @NotBlank @Email
    @Size(max = 150)
    private String email;

    @NotBlank @Size(min = 7, max = 32)
    private String phone;

    @Size(max = 64)
    private String businessType;

}
