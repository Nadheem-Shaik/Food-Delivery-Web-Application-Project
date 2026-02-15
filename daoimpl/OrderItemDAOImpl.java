package com.tap.daoimpl;  
import java.sql.Connection;  
import java.sql.DriverManager;  
import java.sql.PreparedStatement;  
import java.sql.ResultSet;  
import java.util.ArrayList;  
import java.util.List;  
import com.tap.dao.OrderItemDAO;  
import com.tap.model.OrderItem;  
public class OrderItemDAOImpl implements OrderItemDAO {  
	private static final String URL = "jdbc:mysql://localhost:3306/project1";  
	private static final String USERNAME = "root";  
	private static final String PASSWORD = "Nadheem@35";  
	private static final String INSERT =  
			"INSERT INTO orderitem (orderId, menuId, price, quantity, totalPrice) VALUES (?, ?, ?, ?, ?)";  
	private static final String SELECT_BY_ORDER_ID =  
			"SELECT * FROM orderitem WHERE orderId = ?";  
	private static final String SELECT_BY_ID =  
			"SELECT * FROM orderitem WHERE orderItemId = ?";  
	private static final String DELETE_BY_ORDER_ID =  
			"DELETE FROM orderitem WHERE orderId = ?";  
	static {  
		try {  
			Class.forName("com.mysql.cj.jdbc.Driver");  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
	}  
	private Connection getConnection() throws Exception {  
		return DriverManager.getConnection(URL, USERNAME, PASSWORD);  
	}  
	//      
//	Insert Order Item  
	@Override  
	public int insertOrderItem(OrderItem item) {  
		int status = 0;  
		try (Connection con = getConnection();  
				PreparedStatement ps = con.prepareStatement(INSERT)) {  
			ps.setInt(1, item.getOrderId());  
			ps.setInt(2, item.getMenuId());  
			ps.setDouble(3, item.getPrice());  
			ps.setInt(4, item.getQuantity());  
			ps.setDouble(5, item.getTotalPrice());  
			status = ps.executeUpdate();  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return status;  
	}  
	//      
//	Get all items of an order  
	@Override  
	public List<OrderItem> getOrderItemsByOrderId(int orderId) {  
		List<OrderItem> list = new ArrayList<>();  
		try (Connection con = getConnection();  
				PreparedStatement ps = con.prepareStatement(SELECT_BY_ORDER_ID)) {  
			ps.setInt(1, orderId);  
			ResultSet rs = ps.executeQuery();  
			while (rs.next()) {  
				OrderItem item = new OrderItem();  
				item.setOrderItemId(rs.getInt("order_item_id"));  
				item.setOrderId(rs.getInt("order_id"));  
				item.setMenuId(rs.getInt("menu_id"));  
				item.setPrice(rs.getDouble("price"));  
				item.setQuantity(rs.getInt("quantity"));  
				item.setTotalPrice(rs.getDouble("total_price"));  
				list.add(item);  
			}  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return list;  
	}  
	//      
//	Get single order item  
	@Override  
	public OrderItem getOrderItemById(int orderItemId) {  
		OrderItem item = null;  
		try (Connection con = getConnection();  
				PreparedStatement ps = con.prepareStatement(SELECT_BY_ID)) {  
			ps.setInt(1, orderItemId);  
			ResultSet rs = ps.executeQuery();  
			if (rs.next()) {  
				item = new OrderItem();  
				item.setOrderItemId(rs.getInt("order_item_id"));  
				item.setOrderId(rs.getInt("order_id"));  
				item.setMenuId(rs.getInt("menu_id"));  
				item.setPrice(rs.getDouble("price"));  
				item.setQuantity(rs.getInt("quantity"));  
				item.setTotalPrice(rs.getDouble("total_price"));  
			}  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return item;  
	}  
	//      
//	Delete items after order cancel  
	@Override  
	public int deleteOrderItemsByOrderId(int orderId) {  
		int status = 0;  
		try (Connection con = getConnection();  
				PreparedStatement ps = con.prepareStatement(DELETE_BY_ORDER_ID)) {  
			ps.setInt(1, orderId);  
			status = ps.executeUpdate();  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return status;  
	}  
}