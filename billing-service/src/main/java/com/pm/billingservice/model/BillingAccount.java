package com.pm.billingservice.model;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class BillingAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID patientId;

    // Needed by JPA, which creates an empty object and then fills it in
    protected BillingAccount() {
    }

    public BillingAccount(UUID patientId) {
        this.patientId = patientId;
    }

    public UUID getId() {
        return id;
    }

    public UUID getPatientId() {
        return patientId;
    }
}
