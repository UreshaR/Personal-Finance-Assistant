package com.uresha.finance_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uresha.finance_service.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}