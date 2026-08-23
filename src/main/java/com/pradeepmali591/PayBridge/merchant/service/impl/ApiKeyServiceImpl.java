package com.pradeepmali591.PayBridge.merchant.service.impl;

import com.pradeepmali591.PayBridge.common.exception.ResourceNotFoundException;
import com.pradeepmali591.PayBridge.common.util.RandomizerUtil;
import com.pradeepmali591.PayBridge.merchant.dto.request.CreateApiKeyRequest;
import com.pradeepmali591.PayBridge.merchant.dto.response.ApiKeyCreateResponse;
import com.pradeepmali591.PayBridge.merchant.entity.ApiKey;
import com.pradeepmali591.PayBridge.merchant.entity.Merchant;
import com.pradeepmali591.PayBridge.merchant.repository.ApiKeyRespoitory;
import com.pradeepmali591.PayBridge.merchant.repository.MerchantRepository;
import com.pradeepmali591.PayBridge.merchant.service.ApiKeyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApiKeyServiceImpl implements ApiKeyService {

    private final MerchantRepository merchantRepository;
    private final ApiKeyRespoitory apiKeyRespoitory;

    @Override
    public ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request) {
        Merchant merchant = merchantRepository.findById(merchantId)
                .orElseThrow(() -> new ResourceNotFoundException("merchant", merchantId));

        String keyId = "rzp_"+request.environment().name().toUpperCase()+ RandomizerUtil.randomBase64(24);
        String rawSecret = RandomizerUtil.randomBase64(40);

        ApiKey apiKey = ApiKey.builder()
                .merchant(merchant)
                .keyId(keyId)
                .keySecretHash(rawSecret)  //ToDo: encode with BcryptPasswordEncoder
                .environment(request.environment())
                .build();

        apiKey = apiKeyRespoitory.save(apiKey);

        return new ApiKeyCreateResponse(apiKey.getId(), keyId, rawSecret, request.environment());
    }
}
