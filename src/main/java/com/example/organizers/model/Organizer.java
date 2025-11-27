package com.example.organizers.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.Instant;

@Entity
@Data
@Table(name = "organizers",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_organizer_code", columnNames = "organizer_code"),
                @UniqueConstraint(name = "uk_organizer_email", columnNames = "email"),
                @UniqueConstraint(name = "uk_organizer_phone", columnNames = "phone")
        },
        indexes = {
                @Index(name = "idx_organizers_name", columnList = "name"),
                @Index(name = "idx_organizers_email", columnList = "email"),
                @Index(name = "idx_organizers_phone", columnList = "phone")
        })
@SQLDelete(sql = "UPDATE organizers SET deleted = true WHERE id = ?")
@Where(clause = "deleted = false")
public class Organizer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "organizer_code", nullable = false, updatable = false, length = 16)
    private String organizerCode; // e.g., ORG00001

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 150)
    private String email;

    @Column(nullable = false, length = 32)
    private String phone;

    @Column(length = 64)
    private String businessType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private OrganizerStatus status;

    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    @Column(nullable = false)
    private boolean deleted = false;

    @PrePersist
    public void prePersist() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
        if (this.status == null) this.status = OrganizerStatus.ACTIVE;
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = Instant.now();
    }
}