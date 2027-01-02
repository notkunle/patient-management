package com.pm.billingservice.mapper;

import com.pm.billingservice.dto.BillingAccountRequestDTO;
import com.pm.billingservice.dto.BillingAccountResponseDTO;
import com.pm.billingservice.model.BillingAccount;

public class BillingAccountMapper {

    public static BillingAccount toModel(BillingAccountRequestDTO requestDTO) {
        return new BillingAccount(requestDTO.getPatientId());
    }

    public static BillingAccountResponseDTO toDto(BillingAccount account) {
        BillingAccountResponseDTO responseDTO = new BillingAccountResponseDTO();

        responseDTO.setId(account.getId().toString());
        responseDTO.setPatientId(account.getPatientId().toString());

        return responseDTO;
    }
}
