package com.pradeepmali591.PayBridge.merchant.service;

import com.pradeepmali591.PayBridge.merchant.dto.request.MerchantSignupRequest;
import com.pradeepmali591.PayBridge.merchant.dto.response.MerchantResponse;

public interface AuthService {

    MerchantResponse signup(MerchantSignupRequest request);
}
