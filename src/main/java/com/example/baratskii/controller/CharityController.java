package com.example.baratskii.controller;

import com.example.baratskii.entity.Charity;
import com.example.baratskii.service.CharityService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/charities")
public class CharityController {

    private final CharityService charityService;

    public CharityController(CharityService charityService) {
        this.charityService = charityService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Charity create(@Valid @RequestBody CharityCreateRequest req) {
        return charityService.create(req);
    }

    @GetMapping
    public List<Charity> getAll() {
        return charityService.getAll();
    }

    @GetMapping("/{id}")
    public Charity getById(@PathVariable Long id) {
        return charityService.getById(id);
    }

    @PutMapping("/{id}")
    public Charity update(@PathVariable Long id, @Valid @RequestBody CharityCreateRequest req) {
        return charityService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        charityService.delete(id);
    }
}
