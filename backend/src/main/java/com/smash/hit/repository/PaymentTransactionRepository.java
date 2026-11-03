package com.smash.hit.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.PaymentStatus;
import com.smash.hit.entity.PaymentTransaction;

public interface PaymentTransactionRepository
        extends JpaRepository<PaymentTransaction, Long> {

    List<PaymentTransaction> findByUser_Id(Long userId);

    Optional<PaymentTransaction> findByTransactionId(String transactionId);

    List<PaymentTransaction> findByPaymentStatus(PaymentStatus paymentStatus);

    boolean existsByTransactionId(String transactionId);
}