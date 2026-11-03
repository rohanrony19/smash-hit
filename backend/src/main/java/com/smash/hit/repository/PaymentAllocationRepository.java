package com.smash.hit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.PaymentAllocation;

public interface PaymentAllocationRepository
        extends JpaRepository<PaymentAllocation, Long> {

    List<PaymentAllocation> findByPaymentTransaction_Id(Long paymentTransactionId);

    List<PaymentAllocation> findByBooking_Id(Long bookingId);

    List<PaymentAllocation> findByMembership_Id(Long membershipId);

    List<PaymentAllocation> findByOrder_Id(Long orderId);
}