package com.foodOrderingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodOrderingSystem.entity.Order;

public interface UserRepository extends JpaRepository<Order, Long>{

}
