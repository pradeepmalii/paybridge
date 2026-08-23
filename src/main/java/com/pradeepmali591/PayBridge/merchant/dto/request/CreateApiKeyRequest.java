package com.pradeepmali591.PayBridge.merchant.dto.request;

import com.pradeepmali591.PayBridge.common.enums.Environment;

public record CreateApiKeyRequest(
        Environment environment
) {}
