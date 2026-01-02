package com.tap.DAO;

import java.util.List;

import com.tap.model.Restaurant;
import com.tap.model.userold;

public interface Restaurant_DAO {
	void insertRestaurant(Restaurant restaurant);
	Restaurant getRestaurant(int restaurantId);
	void updateRestaurant(Restaurant restaurant);
	void deleteRestaurant(int restaurantId);
	List<Restaurant> getAllRestaurants();
}
