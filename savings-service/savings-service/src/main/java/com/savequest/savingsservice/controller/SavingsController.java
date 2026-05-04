package com.savequest.savingsservice.controller;

import com.savequest.savingsservice.model.SavingsDeposit;
import com.savequest.savingsservice.repository.SavingsDepositRepository;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/savings")
public class SavingsController {

    private final SavingsDepositRepository savingsDepositRepository;
    private final RestTemplate restTemplate;

    public SavingsController(SavingsDepositRepository savingsDepositRepository,
                             RestTemplate restTemplate) {
        this.savingsDepositRepository = savingsDepositRepository;
        this.restTemplate = restTemplate;
    }

    @PostMapping("/deposit")
    public SavingsDeposit deposit(@RequestBody DepositRequest request) {

        // 1. Save deposit
        SavingsDeposit deposit = new SavingsDeposit(
                request.getUserId(),
                request.getAmount()
        );

        SavingsDeposit saved = savingsDepositRepository.save(deposit);

        // 2. Call rewards-service 🔥
        String rewardsUrl = "http://localhost:8083/rewards/award";

        Map<String, Object> rewardRequest = new HashMap<>();
        rewardRequest.put("userId", request.getUserId());
        rewardRequest.put("amountSaved", request.getAmount());

        restTemplate.postForObject(rewardsUrl, rewardRequest, Object.class);

        return saved;
    }

    @GetMapping("/history/{userId}")
    public List<SavingsDeposit> getHistory(@PathVariable Long userId) {
        return savingsDepositRepository.findByUserId(userId);
    }

    public static class DepositRequest {
        private Long userId;
        private BigDecimal amount;

        public Long getUserId() { return userId; }
        public BigDecimal getAmount() { return amount; }

        public void setUserId(Long userId) { this.userId = userId; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }
    }
}