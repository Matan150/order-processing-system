package com.matan.order_api.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.matan.order_api.entities.OrderEntity;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long>{
    Optional<OrderEntity> findByOrderId(String orderId);
    List<OrderEntity> findByCustomerEmail(String customerEmail);
    
}
