package com.foodOrderingSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.foodOrderingSystem.entity.MenuItem;
import com.foodOrderingSystem.entity.Order;
import com.foodOrderingSystem.entity.Restaurant;
import com.foodOrderingSystem.repository.MenuItemRepository;
import com.foodOrderingSystem.repository.OrderRepository;
import com.foodOrderingSystem.repository.RestaurantRepository;

@Service
public class FoodService {

    @Autowired
    private RestaurantRepository restaurantRepo;

    @Autowired
    private MenuItemRepository menuRepo;

    @Autowired
    private OrderRepository orderRepo;

    public Restaurant addRestaurant(Restaurant r) {
        return restaurantRepo.save(r);
    }

    public MenuItem addMenu(MenuItem m) {
        return menuRepo.save(m);
    }

    public List<Restaurant> getRestaurants() {
        return restaurantRepo.findAll();
    }

    public Order placeOrder(Order o) {
        o.setStatus("PLACED");
        return orderRepo.save(o);
    }
}
