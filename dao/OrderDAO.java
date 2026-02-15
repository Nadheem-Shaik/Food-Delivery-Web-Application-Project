package com.tap.dao;  
import java.util.ArrayList;  
import com.tap.model.Order;  
public interface OrderDAO {  
	int addOrder(Order order);  
	ArrayList<Order> fetchAllOrders();  
	ArrayList<Order> fetchOrdersByUserId(int userId);  
	ArrayList<Order> fetchOrdersByRestaurantId(int restaurantId);  
	Order fetchOrderById(int orderId);  
}