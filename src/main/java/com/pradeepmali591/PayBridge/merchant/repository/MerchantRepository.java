package com.pradeepmali591.PayBridge.merchant.repository;

import com.pradeepmali591.PayBridge.merchant.entity.Merchant;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MerchantRepository
        extends JpaRepository<Merchant, UUID> {

    boolean existsByEmail(String email);


}
