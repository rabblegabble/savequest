package com.savequest.rewardsservice.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reward_transactions")
public class RewardTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Integer points;

    private String reason;

    private LocalDateTime createdAt = LocalDateTime.now();

    public RewardTransaction() {}

    public RewardTransaction(Long userId, Integer points, String reason) {
        this.userId = userId;
        this.points = points;
        this.reason = reason;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Integer getPoints() { return points; }
    public String getReason() { return reason; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setUserId(Long userId) { this.userId = userId; }
    public void setPoints(Integer points) { this.points = points; }
    public void setReason(String reason) { this.reason = reason; }
}