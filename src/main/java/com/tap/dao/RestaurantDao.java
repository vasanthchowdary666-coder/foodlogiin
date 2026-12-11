package com.tap.dao;

import java.util.List;

import com.tap.model.Restaurant;

public interface RestaurantDao {

	// Insert Restaurant
	void addRestaurant(Restaurant restaurant);

	// Fetch Restaurant by ID
	Restaurant getRestaurant(int restaurantId);

	// Update Restaurant
	void updateRestaurant(Restaurant restaurant);

	// Delete Restaurant
	void deleteRestaurant(int restaurantId);

	// Fetch All Restaurants
	List<Restaurant> getAllRestaurants();

}