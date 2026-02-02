package com.example.baratskii.service;

import com.example.baratskii.controller.DonationCreateRequest;
import com.example.baratskii.entity.Charity;
import com.example.baratskii.entity.Donation;
import com.example.baratskii.entity.Donor;
import com.example.baratskii.repository.DonationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DonationService {

    private final DonationRepository donationRepository;
    private final DonorService donorService;
    private final CharityService charityService;

    public DonationService(DonationRepository donationRepository, DonorService donorService, CharityService charityService) {
        this.donationRepository = donationRepository;
        this.donorService = donorService;
        this.charityService = charityService;
    }

    public Donation create(DonationCreateRequest req) {
        Donor donor = donorService.getById(req.getDonorId());
        Charity charity = charityService.getById(req.getCharityId());

        Donation donation = new Donation();
        donation.setAmount(req.getAmount());
        donation.setDonationDate(LocalDate.now());
        donation.setDonor(donor);
        donation.setCharity(charity);

        return donationRepository.save(donation);
    }

    public List<Donation> getAll() {
        return donationRepository.findAll();
    }

    public List<Donation> byDonor(Long donorId) {
        return donationRepository.findByDonorId(donorId);
    }

    public List<Donation> byCharity(Long charityId) {
        return donationRepository.findByCharityId(charityId);
    }
}
