package com.savequest.savingsservice.repository;

import com.savequest.savingsservice.model.SavingsDeposit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SavingsDepositRepository extends JpaRepository<SavingsDeposit, Long> {
    List<SavingsDeposit> findByUserId(Long userId);
}