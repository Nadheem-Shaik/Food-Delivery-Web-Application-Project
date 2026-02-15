package com.tap.daoimpl;  
import java.sql.Connection;  
import java.sql.DriverManager;  
import java.sql.PreparedStatement;  
import java.sql.ResultSet;  
import java.sql.Statement;  
import java.sql.SQLException;  
import java.time.LocalDateTime;  
import java.util.ArrayList;  
import com.tap.dao.OrderDAO;  
import com.tap.model.Order;  
public class OrderDAOImpl implements OrderDAO {  
	ArrayList<Order> orderList = new ArrayList<>();  
	int status = 0;  
	// SQL Queries  
	String insert =  
			"INSERT INTO orders (userId, restaurantId, name, email, phone, address, " +  
					"paymentMethod, totalAmount, status) VALUES (?,?,?,?,?,?,?,?,?)";  
	String selectAll =  
			"SELECT * FROM orders";  
	String selectByUserId =  
			"SELECT * FROM orders WHERE userId = ?";  
	String selectByRestaurantId =  
			"SELECT * FROM orders WHERE restaurantId = ?";  
	String selectByOrderId =  
			"SELECT * FROM orders WHERE orderId = ?";  
	// JDBC objects  
	private Connection con = null;  
	private PreparedStatement pstmt = null;  
	private Statement stmt = null;  
	private ResultSet res = null;  
	public OrderDAOImpl() {  
		try {  
			Class.forName("com.mysql.cj.jdbc.Driver");  
			System.out.println("Order Driver Loaded");  
			con = DriverManager.getConnection(  
					"jdbc:mysql://localhost:3306/project1",  
					"root",  
					"Nadheem@35");  
			System.out.println("Order DB Connected");  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
	}  
	//     
//	Add Order  
	@Override  
	public int addOrder(Order order) {  
		int orderId = 0;  
		try {  
			pstmt = con.prepareStatement(insert,Statement.RETURN_GENERATED_KEYS);  
			pstmt.setInt(1, order.getUserId());  
			pstmt.setInt(2, order.getRestaurantId());  
			pstmt.setString(3, order.getName());  
			pstmt.setString(4, order.getEmail());  
			pstmt.setString(5, order.getPhone());  
			pstmt.setString(6, order.getAddress());  
			pstmt.setString(7, order.getPaymentMethod());  
			pstmt.setDouble(8, order.getTotalAmount());  
			pstmt.setString(9, order.getStatus());  
			status = pstmt.executeUpdate();  
			res = pstmt.getGeneratedKeys();  
			while(res.next()) {  
				orderId = res.getInt(1);  
			}  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return orderId;  
	}  
	//     
//	Fetch All Orders  
	@Override  
	public ArrayList<Order> fetchAllOrders() {  
		try {  
			stmt = con.createStatement();  
			res = stmt.executeQuery(selectAll);  
			orderList = extractOrders(res);  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return orderList;  
	}  
	//     
//	Fetch Orders By User  
	@Override  
	public ArrayList<Order> fetchOrdersByUserId(int userId) {  
		try {  
			pstmt = con.prepareStatement(selectByUserId);  
			pstmt.setInt(1, userId);  
			res = pstmt.executeQuery();  
			orderList = extractOrders(res);  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return orderList;  
	}  
	//     
//	Fetch Orders By Restaurant  
	@Override  
	public ArrayList<Order> fetchOrdersByRestaurantId(int restaurantId) {  
		try {  
			pstmt = con.prepareStatement(selectByRestaurantId);  
			pstmt.setInt(1, restaurantId);  
			res = pstmt.executeQuery();  
			orderList = extractOrders(res);  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return orderList;  
	}  
	//     
//	Fetch Order By ID  
	@Override  
	public Order fetchOrderById(int orderId) {  
		Order order = null;  
		try {  
			pstmt = con.prepareStatement(selectByOrderId);  
			pstmt.setInt(1, orderId);  
			res = pstmt.executeQuery();  
			if (res.next()) {  
				order = mapOrder(res);  
			}  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return order;  
	}  
	//     
//	Helper: ResultSet → List<Order>  
	private ArrayList<Order> extractOrders(ResultSet res) throws SQLException {  
		ArrayList<Order> list = new ArrayList<>();  
		while (res.next()) {  
			list.add(mapOrder(res));  
		}  
		return list;  
	}  
	//     
//	Helper: ResultSet → Order  
	private Order mapOrder(ResultSet res) throws SQLException {  
		Order order = new Order();  
		order.setOrderId(res.getInt("orderId"));  
		order.setUserId(res.getInt("userId"));  
		order.setRestaurantId(res.getInt("restaurantId"));  
		order.setName(res.getString("name"));  
		order.setEmail(res.getString("email"));  
		order.setPhone(res.getString("phone"));  
		order.setAddress(res.getString("address"));  
		order.setPaymentMethod(res.getString("paymentMethod"));  
		order.setTotalAmount(res.getDouble("totalAmount"));  
		order.setStatus(res.getString("status"));  
		if (res.getTimestamp("orderDate") != null) {  
			order.setOrderDate(  
					res.getTimestamp("orderDate").toLocalDateTime()  
					);  
		}  
		return order;  
	}  
}