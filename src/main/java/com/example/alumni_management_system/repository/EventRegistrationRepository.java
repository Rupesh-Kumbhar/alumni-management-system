package com.example.alumni_management_system.repository;


import com.example.alumni_management_system.entity.EventRegistration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRegistrationRepository extends JpaRepository<EventRegistration, Long> {
    boolean existsByAlumni_AlumniIdAndEvent_EventId(Long alumniId, Long eventId);
    long countByEvent_EventId(Long eventId);
}
