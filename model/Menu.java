package com.tap.model;  
public class Menu {  
	private int menuID;  
	private int restaurantId;  
	private String menuName;  
	private float price;  
	private String description;  
	private boolean isAvaliable;  
	private String imagepath;  
	public Menu() {  
		// TODO Auto-generated constructor stub  
	}  
	public Menu(int menuID, int restaurantId, String menuName, float price, String description, boolean 
			isAvaliable,  
			String imagepath) {  
		super();  
		this.menuID = menuID;  
		this.restaurantId = restaurantId;  
		this.menuName = menuName;  
		this.price = price;  
		this.description = description;  
		this.isAvaliable = isAvaliable;  
		this.imagepath = imagepath;  
	}  
	public Menu(int restaurantId, String menuName, float price, String description, boolean isAvaliable,  
			String imagepath) {  
		super();  
		this.restaurantId = restaurantId;  
		this.menuName = menuName;  
		this.price = price;  
		this.description = description;  
		this.isAvaliable = isAvaliable;  
		this.imagepath = imagepath;  
	}  
	public int getMenuID() {  
		return menuID;  
	}  
	public void setMenuID(int menuID) {  
		this.menuID = menuID;  
	}  
	public int getRestaurantId() {  
		return restaurantId;  
	}  
	public void setRestaurantId(int restaurantId) {  
		this.restaurantId = restaurantId;  
	}  
	public String getMenuName() {  
		return menuName;  
	}  
	public void setMenuName(String menuName) {  
		this.menuName = menuName;  
	}  
	public float getPrice() {  
		return price;  
	}  
	public void setPrice(float price) {  
		this.price = price;  
	}  
	public String getDescription() {  
		return description;  
	}  
	public void setDescription(String description) {  
		this.description = description;  
	}  
	public boolean isAvaliable() {  
		return isAvaliable;  
	}  
	public void setAvaliable(boolean isAvaliable) {  
		this.isAvaliable = isAvaliable;  
	}  
	public String getImagepath() {  
		return imagepath;  
	}  
	public void setImagepath(String imagepath) {  
		this.imagepath = imagepath;  
	}  
	@Override  
	public String toString() {  
		return "Menu [menuID=" + menuID + ", restaurantId=" + restaurantId + ", menuName=" + 
				menuName + ", price="  
				+ price + ", description=" + description + ", isAvaliable=" + isAvaliable + ", imagepath=" + imagepath  
				+ "]";  
	}  
}