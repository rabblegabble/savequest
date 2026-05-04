package com.savequest.rewardsservice.repository;

import com.savequest.rewardsservice.model.RewardTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RewardTransactionRepository extends JpaRepository<RewardTransaction, Long> {
    List<RewardTransaction> findByUserId(Long userId);
}