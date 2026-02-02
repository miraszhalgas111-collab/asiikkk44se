package com.example.baratskii.service;

import com.example.baratskii.controller.DonorCreateRequest;
import com.example.baratskii.controller.NotFoundException;
import com.example.baratskii.entity.Donor;
import com.example.baratskii.repository.DonorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonorService {

    private final DonorRepository donorRepository;

    public DonorService(DonorRepository donorRepository) {
        this.donorRepository = donorRepository;
    }

    public Donor create(DonorCreateRequest req) {
        if (donorRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + req.getEmail());
        }
        return donorRepository.save(new Donor(req.getName(), req.getEmail()));
    }

    public List<Donor> getAll() {
        return donorRepository.findAll();
    }

    public Donor getById(Long id) {
        return donorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Donor not found: " + id));
    }

    public Donor update(Long id, DonorCreateRequest req) {
        Donor donor = getById(id);
        donor.setName(req.getName());
        donor.setEmail(req.getEmail());
        return donorRepository.save(donor);
    }

    public void delete(Long id) {
        donorRepository.delete(getById(id));
    }
}
