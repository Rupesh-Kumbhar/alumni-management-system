package com.example.alumni_management_system.controller;



import com.example.alumni_management_system.entity.Donation;
import com.example.alumni_management_system.repository.DonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/admin/donations")
@PreAuthorize("hasRole('ADMIN')")
@CrossOrigin(origins = "*")
public class AdminDonationController {
    @Autowired private DonationRepository donationRepository;

    @GetMapping
    public Page<Donation> getAllDonations(@RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return donationRepository.findAll(pageable);
    }

    @GetMapping("/total")
    public ResponseEntity<BigDecimal> getTotalDonations() {
        return ResponseEntity.ok(donationRepository.getTotalDonations());
    }

    @GetMapping("/alumni/{alumniId}")
    public Page<Donation> getDonationsByAlumni(@PathVariable Long alumniId,
                                               @RequestParam(defaultValue = "0") int page,
                                               @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return donationRepository.findByAlumni_AlumniId(alumniId, pageable);
    }
}