package com.example.baratskii.service;

import com.example.baratskii.controller.CharityCreateRequest;
import com.example.baratskii.controller.NotFoundException;
import com.example.baratskii.entity.Charity;
import com.example.baratskii.repository.CharityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CharityService {

    private final CharityRepository charityRepository;

    public CharityService(CharityRepository charityRepository) {
        this.charityRepository = charityRepository;
    }

    public Charity create(CharityCreateRequest req) {
        if (charityRepository.existsByName(req.getName())) {
            throw new IllegalArgumentException("Charity name already exists: " + req.getName());
        }
        return charityRepository.save(new Charity(req.getName(), req.getDescription()));
    }

    public List<Charity> getAll() {
        return charityRepository.findAll();
    }

    public Charity getById(Long id) {
        return charityRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Charity not found: " + id));
    }

    public Charity update(Long id, CharityCreateRequest req) {
        Charity charity = getById(id);
        charity.setName(req.getName());
        charity.setDescription(req.getDescription());
        return charityRepository.save(charity);
    }

    public void delete(Long id) {
        charityRepository.delete(getById(id));
    }
}
