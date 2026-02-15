package com.tap.model;  
public class Restaurant {  
	private int restaurantId;  
	private String restaurantName;  
	private int deliveryTime;  
	private String cuisineType;  
	private String address;  
	private float rating;  
	private boolean isAvailable;  
	private int adminId;  
	private String imagePath;  
	public Restaurant() {  
		// TODO Auto-generated constructor stub  
	}  
	public Restaurant(int restaurantId, String restaurantName, int deliveryTime, String cuisineType, String 
			address,  
			float rating, boolean isAvailable, int adminId, String imagePath) {  
		super();  
		this.restaurantId = restaurantId;  
		this.restaurantName = restaurantName;  
		this.deliveryTime = deliveryTime;  
		this.cuisineType = cuisineType;  
		this.address = address;  
		this.rating = rating;  
		this.isAvailable = isAvailable;  
		this.adminId = adminId;  
		this.imagePath = imagePath;  
	}  
	public Restaurant(String restaurantName, int deliveryTime, String cuisineType, String address, float 
			rating,  
			boolean isAvailable, int adminId, String imagePath) {  
		super();  
		this.restaurantName = restaurantName;  
		this.deliveryTime = deliveryTime;  
		this.cuisineType = cuisineType;  
		this.address = address;  
		this.rating = rating;  
		this.isAvailable = isAvailable;  
		this.adminId = adminId;  
		this.imagePath = imagePath;  
	}  
	public int getRestaurantId() {  
		return restaurantId;  
	}  
	public void setRestaurantId(int restaurantId) {  
		this.restaurantId = restaurantId;  
	}  
	public String getRestaurantName() {  
		return restaurantName;  
	}  
	public void setRestaurantName(String restaurantName) {  
		this.restaurantName = restaurantName;  
	}  
	public int getDeliveryTime() {  
		return deliveryTime;  
	}  
	public void setDeliveryTime(int deliveryTime) {  
		this.deliveryTime = deliveryTime;  
	}  
	public String getCuisineType() {  
		return cuisineType;  
	}  
	public void setCuisineType(String cuisineType) {  
		this.cuisineType = cuisineType;  
	}  
	public String getAddress() {  
		return address;  
	}  
	public void setAddress(String address) {  
		this.address = address;  
	}  
	public float getRating() {  
		return rating;  
	}  
	public void setRating(float rating) {  
		this.rating = rating;  
	}  
	public boolean isAvailable() {  
		return isAvailable;  
	}  
	public void setAvailable(boolean isAvailable) {  
		this.isAvailable = isAvailable;  
	}  
	public int getAdminId() {  
		return adminId;  
	}  
	public void setAdminId(int adminId) {  
		this.adminId = adminId;  
	}  
	public String getImagePath() {  
		return imagePath;  
	}  
	public void setImagePath(String imagePath) {  
		this.imagePath = imagePath;  
	}  
	@Override  
	public String toString() {  
		return "Restaurant [restaurantId=" + restaurantId + ", restaurantName=" + restaurantName + ", deliveryTime="  
						+ deliveryTime + ", cuisineType=" + cuisineType + ", address=" + address + ", rating=" + rating  
						+ ", isAvailable=" + isAvailable + ", adminId=" + adminId + ", imagePath=" + imagePath + "]";  
	}  
}