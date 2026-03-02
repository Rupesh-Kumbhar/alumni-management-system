package com.example.alumni_management_system.controller;

import com.example.alumni_management_system.entity.Alumni;
import com.example.alumni_management_system.entity.Event;
import com.example.alumni_management_system.entity.EventRegistration;
import com.example.alumni_management_system.repository.AlumniRepository;
import com.example.alumni_management_system.repository.EventRepository;
import com.example.alumni_management_system.repository.EventRegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class EventController {
    @Autowired private EventRepository eventRepository;
    @Autowired private EventRegistrationRepository registrationRepository;
    @Autowired private AlumniRepository alumniRepository;

    @GetMapping("/upcoming")
    @PreAuthorize("hasRole('ALUMNI') or hasRole('ADMIN')")
    public Page<Event> getUpcomingEvents(@RequestParam(defaultValue = "0") int page,
                                         @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return eventRepository.findByDateTimeAfter(LocalDateTime.now(), pageable);
    }

    @GetMapping("/{eventId}")
    @PreAuthorize("hasRole('ALUMNI') or hasRole('ADMIN')")
    public ResponseEntity<Event> getEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(eventRepository.findById(eventId).orElseThrow());
    }

    @PostMapping("/{eventId}/register")
    @PreAuthorize("hasRole('ALUMNI')")
    public ResponseEntity<?> register(@PathVariable Long eventId,
                                      @AuthenticationPrincipal UserDetails userDetails) {
        Alumni alumni = alumniRepository.findByEmail(userDetails.getUsername()).orElseThrow();
        Event event = eventRepository.findById(eventId).orElseThrow();

        if (registrationRepository.existsByAlumni_AlumniIdAndEvent_EventId(alumni.getAlumniId(), eventId)) {
            return ResponseEntity.badRequest().body("Already registered");
        }
        long registeredCount = registrationRepository.countByEvent_EventId(eventId);
        if (registeredCount >= event.getMaxParticipants()) {
            return ResponseEntity.badRequest().body("Event is full");
        }

        EventRegistration registration = new EventRegistration();
        registration.setAlumni(alumni);
        registration.setEvent(event);
        registration.setRegistrationTime(LocalDateTime.now());
        registrationRepository.save(registration);
        return ResponseEntity.ok("Registered successfully");
    }
}
