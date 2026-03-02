package com.example.alumni_management_system.controller;


import com.example.alumni_management_system.entity.Alumni;
import com.example.alumni_management_system.entity.Donation;
import com.example.alumni_management_system.repository.AlumniRepository;
import com.example.alumni_management_system.repository.DonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/donations")
@CrossOrigin(origins = "*")
public class DonationController {
    @Autowired private DonationRepository donationRepository;
    @Autowired private AlumniRepository alumniRepository;

    static class DonationRequest {
        public java.math.BigDecimal amount;
        public String paymentMethod;
        public LocalDate donationDate;
        public String notes;
    }

    @PostMapping
    @PreAuthorize("hasRole('ALUMNI')")
    public ResponseEntity<?> createDonation(@RequestBody DonationRequest req,
                                            @AuthenticationPrincipal UserDetails userDetails) {
        Alumni alumni = alumniRepository.findByEmail(userDetails.getUsername()).orElseThrow();
        Donation donation = new Donation();
        donation.setAlumni(alumni);
        donation.setAmount(req.amount);
        donation.setPaymentMethod(req.paymentMethod);
        donation.setDonationDate(req.donationDate != null ? req.donationDate : LocalDate.now());
        donation.setNotes(req.notes);
        donationRepository.save(donation);
        return ResponseEntity.ok(donation);
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('ALUMNI')")
    public Page<Donation> getMyDonations(@AuthenticationPrincipal UserDetails userDetails,
                                         @RequestParam(defaultValue = "0") int page,
                                         @RequestParam(defaultValue = "10") int size) {
        Alumni alumni = alumniRepository.findByEmail(userDetails.getUsername()).orElseThrow();
        Pageable pageable = PageRequest.of(page, size);
        return donationRepository.findByAlumni_AlumniId(alumni.getAlumniId(), pageable);
    }
}
