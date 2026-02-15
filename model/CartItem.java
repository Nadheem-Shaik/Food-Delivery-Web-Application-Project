package com.tap.model;  
public class CartItem {  
	private int itemId;  
	private int restaurantId;  
	private String name;  
	private float price;  
	private int quantity;  
	private float subTotal;  
	private String imagePath;  
	public CartItem() {  
		// TODO Auto-generated constructor stub  
	}  
	public CartItem(int itemId, int restaurantId, String name, float price, int quantity, float subTotal,  
			String imagePath) {  
		super();  
		this.itemId = itemId;  
		this.restaurantId = restaurantId;  
		this.name = name;  
		this.price = price;  
		this.quantity = quantity;  
		this.subTotal = subTotal;  
		this.imagePath = imagePath;  
	}  
	public CartItem(int restaurantId, String name, float price, int quantity, float subTotal, String 
			imagePath) {  
		super();  
		this.restaurantId = restaurantId;  
		this.name = name;  
		this.price = price;  
		this.quantity = quantity;  
		this.subTotal = subTotal;  
		this.imagePath = imagePath;  
	}  
	public int getItemId() {  
		return itemId;  
	}  
	public void setItemId(int itemId) {  
		this.itemId = itemId;  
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
	public float getPrice() {  
		return price;  
	}  
	public void setPrice(float price) {  
		this.price = price;  
	}  
	public int getQuantity() {  
		return quantity;  
	}  
	public void setQuantity(int quantity) {  
		this.quantity = quantity;  
	}  
	public float getSubTotal() {  
		return subTotal;  
	}  
	public void setSubTotal(float subTotal) {  
		this.subTotal = subTotal;  
	}  
	public String getImagePath() {  
		return imagePath;  
	}  
	public void setImagePath(String imagePath) {  
		this.imagePath = imagePath;  
	}  
	@Override  
	public String toString() {  
		return "CartItem [itemId=" + itemId + ", restaurantId=" + restaurantId + ", name=" + name + ", price=" + price  
				+ ", quantity=" + quantity + ", subTotal=" + subTotal + ", imagePath=" + imagePath + "]";  
	}  
}