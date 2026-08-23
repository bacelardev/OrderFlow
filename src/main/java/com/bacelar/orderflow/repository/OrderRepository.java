package com.bacelar.orderflow.repository;

import com.bacelar.orderflow.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
