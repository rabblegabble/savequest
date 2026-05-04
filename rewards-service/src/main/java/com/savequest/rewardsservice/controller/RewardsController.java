package com.savequest.rewardsservice.controller;

import com.savequest.rewardsservice.model.RewardTransaction;
import com.savequest.rewardsservice.repository.RewardTransactionRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/rewards")
@CrossOrigin(origins = "*")
public class RewardsController {

    private final RewardTransactionRepository rewardTransactionRepository;

    public RewardsController(RewardTransactionRepository rewardTransactionRepository) {
        this.rewardTransactionRepository = rewardTransactionRepository;
    }

    @PostMapping("/award")
    public RewardTransaction awardPoints(@RequestBody AwardRequest request) {
        int points = request.getAmountSaved().multiply(BigDecimal.TEN).intValue();

        RewardTransaction transaction = new RewardTransaction(
                request.getUserId(),
                points,
                "Saved $" + request.getAmountSaved()
        );

        return rewardTransactionRepository.save(transaction);
    }

    @GetMapping("/history/{userId}")
    public List<RewardTransaction> getRewardHistory(@PathVariable Long userId) {
        return rewardTransactionRepository.findByUserId(userId);
    }

    @GetMapping("/points/{userId}")
    public PointsResponse getTotalPoints(@PathVariable Long userId) {
        int totalPoints = rewardTransactionRepository.findByUserId(userId)
                .stream()
                .mapToInt(RewardTransaction::getPoints)
                .sum();

        return new PointsResponse(userId, totalPoints);
    }

    public static class AwardRequest {
        private Long userId;
        private BigDecimal amountSaved;

        public Long getUserId() { return userId; }
        public BigDecimal getAmountSaved() { return amountSaved; }

        public void setUserId(Long userId) { this.userId = userId; }
        public void setAmountSaved(BigDecimal amountSaved) { this.amountSaved = amountSaved; }
    }

    public static class PointsResponse {
        private Long userId;
        private Integer totalPoints;

        public PointsResponse(Long userId, Integer totalPoints) {
            this.userId = userId;
            this.totalPoints = totalPoints;
        }

        public Long getUserId() { return userId; }
        public Integer getTotalPoints() { return totalPoints; }
    }
}