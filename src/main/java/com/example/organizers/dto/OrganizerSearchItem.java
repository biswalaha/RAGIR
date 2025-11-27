package com.example.organizers.dto;

import lombok.Data;

@Data
public class OrganizerSearchItem {
    private Long id;
    private String organizerCode;
    private String name;
    private String email;
    private String phone;
}
