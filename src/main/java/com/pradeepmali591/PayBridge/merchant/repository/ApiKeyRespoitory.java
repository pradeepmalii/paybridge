package com.pradeepmali591.PayBridge.merchant.repository;

import com.pradeepmali591.PayBridge.merchant.entity.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ApiKeyRespoitory extends JpaRepository<ApiKey, UUID> {


}
