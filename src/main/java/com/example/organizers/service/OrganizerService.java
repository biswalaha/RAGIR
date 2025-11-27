package com.example.organizers.service;

import com.example.organizers.dto.OrganizerCreateRequest;
import com.example.organizers.dto.OrganizerResponse;
import com.example.organizers.dto.OrganizerSearchItem;
import com.example.organizers.model.Organizer;
import com.example.organizers.model.OrganizerStatus;
import com.example.organizers.repo.OrganizerRepository;
import com.example.organizers.web.error.ConflictException;
import com.example.organizers.web.error.NotFoundException;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrganizerService {

    private final OrganizerRepository repo;
    private final OrganizerCodeGenerator codeGenerator;


    public OrganizerService(OrganizerRepository repo, OrganizerCodeGenerator codeGenerator) {
        this.repo = repo;
        this.codeGenerator = codeGenerator;
    }

    @Transactional
    public OrganizerResponse create(OrganizerCreateRequest req) {
        // uniqueness checks
        repo.findByEmail(req.getEmail()).ifPresent(o -> { throw new ConflictException("Email already in use"); });
        repo.findByPhone(req.getPhone()).ifPresent(o -> { throw new ConflictException("Phone already in use"); });

        Organizer entity = new Organizer();
        entity.setName(req.getName().trim());
        entity.setEmail(req.getEmail().trim().toLowerCase());
        entity.setPhone(req.getPhone().trim());
        entity.setBusinessType(req.getBusinessType());
        entity.setStatus(OrganizerStatus.ACTIVE);

        entity.setOrganizerCode(codeGenerator.nextCode(repo));

        Organizer saved = repo.save(entity);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public OrganizerResponse getById(Long id) {
        Organizer o = repo.findById(id).orElseThrow(() -> new NotFoundException("Organizer not found"));
        return toResponse(o);
    }

    @Transactional(readOnly = true)
    public Page<OrganizerSearchItem> search(String q, int page, int size, Sort sort) {
        Pageable pageable = PageRequest.of(page, size, sort);
        String term = (q == null ? "" : q).trim();
        Page<Organizer> res = repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCaseOrPhoneContainingIgnoreCase(
                term, term, term, pageable);
        return res.map(this::toSearchItem);
    }

    private OrganizerResponse toResponse(Organizer o) {
        OrganizerResponse dto = new OrganizerResponse();
        dto.setId(o.getId());
        dto.setOrganizerCode(o.getOrganizerCode());
        dto.setName(o.getName());
        dto.setEmail(o.getEmail());
        dto.setPhone(o.getPhone());
        dto.setBusinessType(o.getBusinessType());
        dto.setStatus(o.getStatus());
        dto.setCreatedAt(o.getCreatedAt());
        dto.setUpdatedAt(o.getUpdatedAt());
        return dto;
    }

    private OrganizerSearchItem toSearchItem(Organizer o) {
        OrganizerSearchItem dto = new OrganizerSearchItem();
        dto.setId(o.getId());
        dto.setOrganizerCode(o.getOrganizerCode());
        dto.setName(o.getName());
        dto.setEmail(o.getEmail());
        dto.setPhone(o.getPhone());
        return dto;
    }
}