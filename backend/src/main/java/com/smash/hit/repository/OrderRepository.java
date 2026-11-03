package com.smash.hit.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.Order;
import com.smash.hit.entity.OrderStatus;

public interface OrderRepository extends JpaRepository<Order, Long>{

	List<Order> findByUser_Id(Long userId);
	
    List<Order> findByStatus(OrderStatus status);
	
    List<Order> findByUser_IdAndStatus(Long userId, OrderStatus status);
	
    List<Order> findAllByOrderByOrderDateDesc();
}
