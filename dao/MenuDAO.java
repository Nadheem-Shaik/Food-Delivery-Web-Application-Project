package com.tap.dao;

import java.util.ArrayList;

import com.tap.model.Menu;

public interface MenuDAO {
	
	int addMenu(Menu m);
	ArrayList<Menu> fetchAllMenu();
	ArrayList<Menu> getMenuByRestaurantId(int restaurantId);
	void updateMenu();
	void deleteMenu();

}