package com.example.alumni_management_system.controller;

import com.example.alumni_management_system.entity.Alumni;
import com.example.alumni_management_system.repository.AlumniRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/alumni")
@CrossOrigin(origins = "*")
public class AlumniController {
    @Autowired private AlumniRepository alumniRepository;

    @GetMapping("/profile")
    @PreAuthorize("hasRole('ALUMNI') or hasRole('ADMIN')")
    public ResponseEntity<Alumni> getMyProfile(@AuthenticationPrincipal UserDetails userDetails) {
        Alumni alumni = alumniRepository.findByEmail(userDetails.getUsername()).orElseThrow();
        return ResponseEntity.ok(alumni);
    }

    @PutMapping("/profile")
    @PreAuthorize("hasRole('ALUMNI')")
    public ResponseEntity<?> updateProfile(@AuthenticationPrincipal UserDetails userDetails, @RequestBody Alumni updatedInfo) {
        Alumni alumni = alumniRepository.findByEmail(userDetails.getUsername()).orElseThrow();
        alumni.setFirstName(updatedInfo.getFirstName());
        alumni.setLastName(updatedInfo.getLastName());
        alumni.setGraduationYear(updatedInfo.getGraduationYear());
        alumni.setDepartment(updatedInfo.getDepartment());
        alumni.setCurrentEmployer(updatedInfo.getCurrentEmployer());
        alumni.setContactNumber(updatedInfo.getContactNumber());
        alumniRepository.save(alumni);
        return ResponseEntity.ok(alumni);
    }

    @GetMapping("/search")
    @PreAuthorize("hasRole('ALUMNI') or hasRole('ADMIN')")
    public Page<Alumni> searchAlumni(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) String dept,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        // Simplified – yet to add custom query
        return alumniRepository.findAll(pageable);
    }
}
