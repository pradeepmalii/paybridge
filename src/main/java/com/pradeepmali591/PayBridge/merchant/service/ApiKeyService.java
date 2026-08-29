package com.pradeepmali591.PayBridge.merchant.service;

import com.pradeepmali591.PayBridge.merchant.dto.request.CreateApiKeyRequest;
import com.pradeepmali591.PayBridge.merchant.dto.response.ApiKeyCreateResponse;
import com.pradeepmali591.PayBridge.merchant.dto.response.ApiKeyResponse;

import java.util.List;
import java.util.UUID;

public interface ApiKeyService {

    ApiKeyCreateResponse create(
            UUID merchantId,
            CreateApiKeyRequest request
    );

    List<ApiKeyResponse> listByMerchant(
            UUID merchantId
    );

    void revoke(
            UUID merchantId,
            UUID keyId);

    ApiKeyCreateResponse rotate(
            UUID merchantId,
            UUID keyId
    );





}
