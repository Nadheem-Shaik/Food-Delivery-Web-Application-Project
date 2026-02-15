package com.tap.model;  
import java.time.LocalDateTime;  
public class Order {  
	private int orderId;  
	// Relations  
	private int userId;  
	private int restaurantId;  
	// Billing details  
	private String name;  
	private String email;  
	private String phone;  
	private String address;  
	// Payment  
	private String paymentMethod;  
	// Order details  
	private double totalAmount;  
	private String status; // PLACED, ACCEPTED, DELIVERED  
	private LocalDateTime orderDate;  
	public Order() {  
		// TODO Auto-generated constructor stub  
	}  
	public Order(int orderId, int userId, int restaurantId, String name, String email, String phone, String 
			address,  
			String paymentMethod, double totalAmount, String status, LocalDateTime orderDate) {  
		super();  
		this.orderId = orderId;  
		this.userId = userId;  
		this.restaurantId = restaurantId;  
		this.name = name;  
		this.email = email;  
		this.phone = phone;  
		this.address = address;  
		this.paymentMethod = paymentMethod;  
		this.totalAmount = totalAmount;  
		this.status = status;  
		this.orderDate = orderDate;  
	}  
	public Order(int userId, int restaurantId, String name, String email, String phone, String address,  
			String paymentMethod, double totalAmount, String status, LocalDateTime orderDate) {  
		super();  
		this.userId = userId;  
		this.restaurantId = restaurantId;  
		this.name = name;  
		this.email = email;  
		this.phone = phone;  
		this.address = address;  
		this.paymentMethod = paymentMethod;  
		this.totalAmount = totalAmount;  
		this.status = status;  
		this.orderDate = orderDate;  
	}  
	public int getOrderId() {  
		return orderId;  
	}  
	public void setOrderId(int orderId) {  
		this.orderId = orderId;  
	}  
	public int getUserId() {  
		return userId;  
	}  
	public void setUserId(int userId) {  
		this.userId = userId;  
	}  
	public int getRestaurantId() {  
		return restaurantId;  
	}  
	public void setRestaurantId(int restaurantId) {  
		this.restaurantId = restaurantId;  
	}  
	public String getName() {  
		return name;  
	}  
	public void setName(String name) {  
		this.name = name;  
	}  
	public String getEmail() {  
		return email;  
	}  
	public void setEmail(String email) {  
		this.email = email;  
	}  
	public String getPhone() {  
		return phone;  
	}  
	public void setPhone(String phone) {  
		this.phone = phone;  
	}  
	public String getAddress() {  
		return address;  
	}  
	public void setAddress(String address) {  
		this.address = address;  
	}  
	public String getPaymentMethod() {  
		return paymentMethod;  
	}  
	public void setPaymentMethod(String paymentMethod) {  
		this.paymentMethod = paymentMethod;  
	}  
	public double getTotalAmount() {  
		return totalAmount;  
	}  
	public void setTotalAmount(double totalAmount) {  
		this.totalAmount = totalAmount;  
	}  
	public String getStatus() {  
		return status;  
	}  
	public void setStatus(String status) {  
		this.status = status;  
	}  
	public LocalDateTime getOrderDate() {  
		return orderDate;  
	}  
	public void setOrderDate(LocalDateTime orderDate) {  
		this.orderDate = orderDate;  
	}  
	@Override  
	public String toString() {  
		return "Order [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId + ", name=" + name  
				+ ", email=" + email + ", phone=" + phone + ", address=" + address + ", paymentMethod=" + 
				paymentMethod  
				+ ", totalAmount=" + totalAmount + ", status=" + status + ", orderDate=" + orderDate + "]";  
	}  
}