package com.fintech.recharge.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(name = "wallet-service")
public interface WalletClient {

    @PostMapping("/api/wallets/debit")
    Map<String, Object> debitWallet(@RequestBody Map<String, Object> request);
}
