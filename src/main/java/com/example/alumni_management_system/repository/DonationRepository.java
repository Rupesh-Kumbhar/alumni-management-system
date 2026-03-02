package com.example.alumni_management_system.repository;


import com.example.alumni_management_system.entity.Donation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;

public interface DonationRepository extends JpaRepository<Donation, Long> {
    Page<Donation> findByAlumni_AlumniId(Long alumniId, Pageable pageable);
    @Query("SELECT SUM(d.amount) FROM Donation d")
    BigDecimal getTotalDonations();
}
