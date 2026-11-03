package com.smash.hit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smash.hit.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long>{

	List<OrderItem> findByOrder_Id(Long orderId);
	
    List<OrderItem> findByProduct_Id(Long productId);
}
