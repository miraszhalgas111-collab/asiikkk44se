package com.example.baratskii.repository;

import com.example.baratskii.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonorRepository extends JpaRepository<Donor, Long> {
    boolean existsByEmail(String email);
}
