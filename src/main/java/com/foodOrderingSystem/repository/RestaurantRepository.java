package com.foodOrderingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodOrderingSystem.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long>{

}
