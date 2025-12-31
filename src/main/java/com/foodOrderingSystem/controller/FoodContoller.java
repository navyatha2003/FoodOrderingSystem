package com.foodOrderingSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.foodOrderingSystem.entity.MenuItem;
import com.foodOrderingSystem.entity.Order;
import com.foodOrderingSystem.entity.Restaurant;
import com.foodOrderingSystem.service.FoodService;

@RestController
@RequestMapping("/api")
public class FoodContoller {

    @Autowired
    private FoodService service;

    @PostMapping("/restaurant")
    public Restaurant addRestaurant(@RequestBody Restaurant r) {
        return service.addRestaurant(r);
    }

    @PostMapping("/menu")
    public MenuItem addMenu(@RequestBody MenuItem m) {
        return service.addMenu(m);
    }

    @GetMapping("/restaurants")
    public List<Restaurant> getRestaurants() {
        return service.getRestaurants();
    }

    @PostMapping("/order")
    public Order placeOrder(@RequestBody Order o) {
        return service.placeOrder(o);
    }
}
