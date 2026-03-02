package com.example.alumni_management_system.repository;


import com.example.alumni_management_system.entity.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;

public interface EventRepository extends JpaRepository<Event, Long> {
    Page<Event> findByDateTimeAfter(LocalDateTime now, Pageable pageable);
}
