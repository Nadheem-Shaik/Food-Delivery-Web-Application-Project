package com.tap.dao;  
import java.util.List;  
import com.tap.model.OrderItem;  
public interface OrderItemDAO {  
	int insertOrderItem(OrderItem orderItem);  
	List<OrderItem> getOrderItemsByOrderId(int orderId);  
	OrderItem getOrderItemById(int orderItemId);  
	int deleteOrderItemsByOrderId(int orderId);  
}