package com.pradeepmali591.PayBridge.merchant.dto.response;

import com.pradeepmali591.PayBridge.common.enums.BusinessType;
import com.pradeepmali591.PayBridge.common.enums.MerchantStatus;

import java.util.UUID;


public record MerchantResponse(

        UUID id,
        String name,
        String email,
        String businessName,
        BusinessType businessType,
        MerchantStatus merchantStatus
) {
}
