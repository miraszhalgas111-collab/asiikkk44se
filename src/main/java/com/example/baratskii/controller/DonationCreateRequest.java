package com.example.baratskii.controller;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class DonationCreateRequest {

    @NotNull(message = "amount is required")
    @DecimalMin(value = "0.01", message = "amount must be >= 0.01")
    private BigDecimal amount;

    @NotNull(message = "donorId is required")
    private Long donorId;

    @NotNull(message = "charityId is required")
    private Long charityId;

    public BigDecimal getAmount() { return amount; }
    public Long getDonorId() { return donorId; }
    public Long getCharityId() { return charityId; }

    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public void setDonorId(Long donorId) { this.donorId = donorId; }
    public void setCharityId(Long charityId) { this.charityId = charityId; }
}
