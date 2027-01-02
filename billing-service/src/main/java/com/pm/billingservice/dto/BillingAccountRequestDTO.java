package com.pm.billingservice.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public class BillingAccountRequestDTO {

    @NotNull(message = "Patient ID is required")
    private UUID patientId;

    public UUID getPatientId() {
        return patientId;
    }

    public void setPatientId(UUID patientId) {
        this.patientId = patientId;
    }
}
