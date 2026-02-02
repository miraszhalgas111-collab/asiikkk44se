package com.example.baratskii.controller;

import com.example.baratskii.entity.Donation;
import com.example.baratskii.service.DonationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donations")
public class DonationController {

    private final DonationService donationService;

    public DonationController(DonationService donationService) {
        this.donationService = donationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Donation create(@Valid @RequestBody DonationCreateRequest req) {
        return donationService.create(req);
    }

    @GetMapping
    public List<Donation> getAll() {
        return donationService.getAll();
    }

    @GetMapping("/by-donor/{donorId}")
    public List<Donation> byDonor(@PathVariable Long donorId) {
        return donationService.byDonor(donorId);
    }

    @GetMapping("/by-charity/{charityId}")
    public List<Donation> byCharity(@PathVariable Long charityId) {
        return donationService.byCharity(charityId);
    }
}
