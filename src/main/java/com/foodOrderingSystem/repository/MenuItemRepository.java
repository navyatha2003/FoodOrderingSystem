package com.foodOrderingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodOrderingSystem.entity.MenuItem;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long>{

}
