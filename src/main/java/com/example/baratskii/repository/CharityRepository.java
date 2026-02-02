package com.example.baratskii.repository;

import com.example.baratskii.entity.Charity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CharityRepository extends JpaRepository<Charity, Long> {
    boolean existsByName(String name);
}
