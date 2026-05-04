package com.savequest.savingsservice.controller;

import com.savequest.savingsservice.model.SavingsDeposit;
import com.savequest.savingsservice.repository.SavingsDepositRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/savings")
@CrossOrigin(origins = "*")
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

        SavingsDeposit deposit = new SavingsDeposit(
                request.getUserId(),
                request.getAmount()
        );

        SavingsDeposit saved = savingsDepositRepository.save(deposit);

        String rewardsUrl = "http://rewards-service:8083/rewards/award";

        Map<String, Object> rewardRequest = new HashMap<>();
        rewardRequest.put("userId", request.getUserId());
        rewardRequest.put("amountSaved", request.getAmount());

        try {
            System.out.println("Awarding points for user " + request.getUserId());
            restTemplate.postForObject(rewardsUrl, rewardRequest, Object.class);
        } catch (Exception e) {
            System.out.println("Rewards service unavailable: " + e.getMessage());
        }

        return saved;
    }

    @GetMapping("/history/{userId}")
    public List<SavingsDeposit> getHistory(@PathVariable Long userId) {
        return savingsDepositRepository.findByUserId(userId);
    }

    public static class DepositRequest {
        private Long userId;
        private BigDecimal amount;

        public Long getUserId() {
            return userId;
        }

        public BigDecimal getAmount() {
            return amount;
        }

        public void setUserId(Long userId) {
            this.userId = userId;
        }

        public void setAmount(BigDecimal amount) {
            this.amount = amount;
        }
    }
}