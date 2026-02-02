package com.example.baratskii.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "donation")
public class Donation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate donationDate;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "donor_id", nullable = false)
    private Donor donor;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "charity_id", nullable = false)
    private Charity charity;

    public Donation() {}

    public Donation(BigDecimal amount, LocalDate donationDate, Donor donor, Charity charity) {
        this.amount = amount;
        this.donationDate = donationDate;
        this.donor = donor;
        this.charity = charity;
    }

    public Long getId() { return id; }
    public BigDecimal getAmount() { return amount; }
    public LocalDate getDonationDate() { return donationDate; }
    public Donor getDonor() { return donor; }
    public Charity getCharity() { return charity; }

    public void setId(Long id) { this.id = id; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setDonationDate(LocalDate donationDate) { this.donationDate = donationDate; }
    public void setDonor(Donor donor) { this.donor = donor; }
    public void setCharity(Charity charity) { this.charity = charity; }
}
