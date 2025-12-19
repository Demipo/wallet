package com.naijasettlement.wallet.repository;

import com.naijasettlement.wallet.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    boolean existsByReference(String key);
}
