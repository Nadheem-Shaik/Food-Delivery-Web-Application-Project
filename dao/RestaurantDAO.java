package com.tap.dao;  
import java.util.ArrayList;  
import com.tap.model.Restaurant;  
public interface RestaurantDAO {  
	int addAllRestaurant(Restaurant r);  
	ArrayList<Restaurant> fetchAllRestaurant();  
	Restaurant getRestaurantById(int restaurantId);  
	void updateRestaurant();  
	void deleteRestaurant();  
}