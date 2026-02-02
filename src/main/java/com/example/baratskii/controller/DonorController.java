package com.example.baratskii.controller;

import com.example.baratskii.entity.Donor;
import com.example.baratskii.service.DonorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donors")
public class DonorController {

    private final DonorService donorService;

    public DonorController(DonorService donorService) {
        this.donorService = donorService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Donor create(@Valid @RequestBody DonorCreateRequest req) {
        return donorService.create(req);
    }

    @GetMapping
    public List<Donor> getAll() {
        return donorService.getAll();
    }

    @GetMapping("/{id}")
    public Donor getById(@PathVariable Long id) {
        return donorService.getById(id);
    }

    @PutMapping("/{id}")
    public Donor update(@PathVariable Long id, @Valid @RequestBody DonorCreateRequest req) {
        return donorService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        donorService.delete(id);
    }
}
