package com.pradeepmali591.PayBridge.merchant.service;

import com.pradeepmali591.PayBridge.merchant.dto.request.CreateApiKeyRequest;
import com.pradeepmali591.PayBridge.merchant.dto.response.ApiKeyCreateResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;


public interface ApiKeyService {

    ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request);




}
