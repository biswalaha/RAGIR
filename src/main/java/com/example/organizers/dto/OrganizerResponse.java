package com.example.organizers.dto;

import com.example.organizers.model.OrganizerStatus;
import lombok.Data;
import java.time.Instant;

@Data
public class OrganizerResponse {

    private Long id;
    private String organizerCode;
    private String name;
    private String email;
    private String phone;
    private String businessType;
    private OrganizerStatus status;
    private Instant createdAt;
    private Instant updatedAt;

}
