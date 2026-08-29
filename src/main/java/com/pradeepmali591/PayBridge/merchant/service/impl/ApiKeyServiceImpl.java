package com.pradeepmali591.PayBridge.merchant.service.impl;

import com.pradeepmali591.PayBridge.common.exception.ResourceNotFoundException;
import com.pradeepmali591.PayBridge.common.util.RandomizerUtil;
import com.pradeepmali591.PayBridge.merchant.dto.request.CreateApiKeyRequest;
import com.pradeepmali591.PayBridge.merchant.dto.response.ApiKeyCreateResponse;
import com.pradeepmali591.PayBridge.merchant.dto.response.ApiKeyResponse;
import com.pradeepmali591.PayBridge.merchant.entity.ApiKey;
import com.pradeepmali591.PayBridge.merchant.entity.Merchant;
import com.pradeepmali591.PayBridge.merchant.repository.ApiKeyRepository;
import com.pradeepmali591.PayBridge.merchant.repository.MerchantRepository;
import com.pradeepmali591.PayBridge.merchant.service.ApiKeyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;



@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ApiKeyServiceImpl implements ApiKeyService {

    private final MerchantRepository merchantRepository;
    private final ApiKeyRepository apiKeyRepository;

    @Override
    @Transactional
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request) {
        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(() -> new ResourceNotFoundException("merchant", merchantId));

        String keyId = "pb_"
                +request.environment().name().toLowerCase()+"_"
                + RandomizerUtil.randomBase64(24);
        //generates the keyId-> rzp + LIVE (in upperCase) + Random value = rzp_LIVE32422r244
        String rawSecret = RandomizerUtil.randomBase64(40);


        ApiKey apiKey = ApiKey.builder()
                .merchant(merchant)
                .keyId(keyId)
                .keySecretHash(rawSecret)  //ToDo: encode with BcryptPasswordEncoder
                .environment(request.environment())
                .build();

        apiKey = apiKeyRepository.save(apiKey);

        return new ApiKeyCreateResponse(apiKey.getId(), keyId, rawSecret, request.environment());
    }


    @Override
    public List<ApiKeyResponse> listByMerchant(UUID merchantId) {
        return apiKeyRepository.findByMerchant_Id(merchantId).stream()
                .map(apiKey -> new ApiKeyResponse(
                        apiKey.getId(),
                        apiKey.getKeyId(),
                        apiKey.getEnvironment(),
                        apiKey.getEnabled(),
                        apiKey.getLastUsedAt(), null))
        .toList();
    }


    @Override
    @Transactional
    public void revoke(UUID merchantId, UUID keyId) {
        ApiKey apiKey = apiKeyRepository.findById(keyId)
                .filter(k -> k.getMerchant().getId().equals(merchantId))
                .orElseThrow(() -> new ResourceNotFoundException("ApiKey", keyId));

        apiKey.setEnabled(false);
        apiKeyRepository.save(apiKey);
    }


    @Override
    @Transactional
    public ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId) {
        ApiKey apiKey = apiKeyRepository.findById(keyId)
                .filter(k -> k.getMerchant().getId().equals(merchantId))
                .orElseThrow(() -> new ResourceNotFoundException("ApiKey", keyId));

        String newRawSecret = RandomizerUtil.randomBase64(40);
        apiKey.setPreviousKeySecretHash(apiKey.getKeySecretHash());
        apiKey.setKeySecretHash(newRawSecret); //ToDo: encode with BcryptPasswordEncoder
        apiKey.setRotatedAt(LocalDateTime.now());
        apiKey.setGracePeriodExpiresAt(LocalDateTime.now().plusHours(24));

        apiKey = apiKeyRepository.save(apiKey);

        return new ApiKeyCreateResponse(apiKey.getId(), apiKey.getKeyId(), newRawSecret, apiKey.getEnvironment());
    }


}
