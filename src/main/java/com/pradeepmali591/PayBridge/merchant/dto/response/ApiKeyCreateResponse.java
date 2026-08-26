package com.pradeepmali591.PayBridge.merchant.dto.response;

import com.pradeepmali591.PayBridge.common.enums.Environment;

import java.util.UUID;

public record ApiKeyCreateResponse(
        UUID id,
        String keyId,
        String keySecret,
        Environment environment
) {
}
