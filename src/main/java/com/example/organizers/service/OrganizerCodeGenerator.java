package com.example.organizers.service;

import com.example.organizers.repo.OrganizerRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class OrganizerCodeGenerator {

    private static final String PREFIX = "ORG";
    private static final int PAD = 5;

    @Transactional
    public String nextCode(OrganizerRepository repo) {
        // Approach: derive from current count + 1, but guard with uniqueness.
        // For production, use a dedicated sequence table. This keeps sample simple.
        long base = repo.count() + 1;
        String code = format(base);
        int maxRetries = 5;
        int attempt = 0;
        while (repo.existsByOrganizerCode(code)) {
            base++;
            code = format(base);
            if (++attempt > maxRetries) throw new DataIntegrityViolationException("Unable to generate unique organizerCode");
        }
        return code;
    }

    private String format(long n) {
        return PREFIX + String.format("%0" + PAD + "d", n);
    }
}

