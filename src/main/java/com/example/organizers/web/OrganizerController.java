package com.example.organizers.web;

import com.example.organizers.dto.OrganizerCreateRequest;
import com.example.organizers.dto.OrganizerResponse;
import com.example.organizers.dto.OrganizerSearchItem;
import com.example.organizers.service.OrganizerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/organizers")
public class OrganizerController {

    private final OrganizerService service;

    public OrganizerController(OrganizerService service) {
        this.service = service;
    }


    @PostMapping("/create")
    public ResponseEntity<OrganizerResponse> create(@Valid @RequestBody OrganizerCreateRequest req) {
        OrganizerResponse created = service.create(req);
        return ResponseEntity
                .created(URI.create("/api/organizers/" + created.getId()))
                .body(created);
    }


    @GetMapping("/{id}")
    public OrganizerResponse getOne(@PathVariable("id") Long id) {
        return service.getById(id);
    }


    @GetMapping("/search")
    public Page<OrganizerSearchItem> search(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "10") int size,
            @RequestParam(name = "sort", defaultValue = "name,asc") String sort,
            @RequestParam(name = "q", required = false) String q
    ) {
        String[] s = sort.split(",");
        Sort.Direction dir = (s.length > 1 && "desc".equalsIgnoreCase(s[1])) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Sort sortObj = Sort.by(dir, s[0]);
        return service.search(q, page, size, sortObj);
    }
}