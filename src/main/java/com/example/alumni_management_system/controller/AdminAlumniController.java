package com.example.alumni_management_system.controller;

import com.example.alumni_management_system.entity.Alumni;
import com.example.alumni_management_system.repository.AlumniRepository;
import com.example.alumni_management_system.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin/alumni")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins = "*")
public class AdminAlumniController {
    @Autowired private AlumniRepository alumniRepository;
    @Autowired private EmailService emailService;

    @GetMapping
    public Page<Alumni> getAllAlumni(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return alumniRepository.findAll(pageable);
    }

    @PostMapping
    public ResponseEntity<?> addAlumni(@RequestBody Alumni alumni) {
        alumni.setRole("ALUMNI");
        // In real app, encode password and handle validation
        return ResponseEntity.ok(alumniRepository.save(alumni));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAlumni(@PathVariable Long id, @RequestBody Alumni alumni) {
        alumni.setAlumniId(id);
        return ResponseEntity.ok(alumniRepository.save(alumni));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteAlumni(@PathVariable Long id) {
        alumniRepository.deleteById(id);
        return ResponseEntity.ok("Deleted");
    }

    static class InviteRequest {
        public List<String> emails;
    }

    @PostMapping("/invite")
    public ResponseEntity<?> invite(@RequestBody InviteRequest req) {
        emailService.sendBulkInvitations(req.emails);
        return ResponseEntity.ok("Invitations sent");
    }
}