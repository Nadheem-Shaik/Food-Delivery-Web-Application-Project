package com.tap.daoimpl;  
import java.sql.Connection;  
import java.sql.DriverManager;  
import java.sql.PreparedStatement;  
import java.sql.ResultSet;  
import java.sql.Statement;  
import java.util.ArrayList;  
import com.tap.dao.RestaurantDAO;  
import com.tap.model.Restaurant;  
public class RestaurantDAOImpl implements RestaurantDAO {  
	private Connection con = null;  
	private PreparedStatement pstmt = null;  
	private Statement stmt = null;  
	private ResultSet res = null;  
	private int status = 0;  
	private ArrayList<Restaurant> restaurantList = new ArrayList<>();  
	// SQL Queries  
	private static final String ADD_RESTAURANT =  "INSERT INTO restaurant (restaurantName, deliveryTime, cuisineType, address, rating, isAvailable, adminId, imagePath) VALUES (?,?,?,?,?,?,?,?)";  
private static final String FETCH_ALL_RESTAURANT =  
"SELECT * FROM restaurant";  
			private static final String GET_RESTAURANT_BY_ID =  
					"SELECT * FROM restaurant WHERE restaurantId = ?";  
			private static final String DELETE_RESTAURANT =  
					"DELETE FROM restaurant WHERE restaurantId = ?";  
			public RestaurantDAOImpl() {  
				try {  
					Class.forName("com.mysql.cj.jdbc.Driver");  
					con = DriverManager.getConnection(  
							"jdbc:mysql://localhost:3306/project1",  
							"root",  
							"Nadheem@35"  
							);  
				} catch (Exception e) {  
					e.printStackTrace();  
				}  
			}  
			// ADD RESTAURANT  
			@Override  
			public int addAllRestaurant(Restaurant r) {  
				try {  
					pstmt = con.prepareStatement(ADD_RESTAURANT);  
					pstmt.setString(1, r.getRestaurantName());  
					pstmt.setInt(2, r.getDeliveryTime());  
					pstmt.setString(3, r.getCuisineType());  
					pstmt.setString(4, r.getAddress());  
					pstmt.setFloat(5, r.getRating());  
					pstmt.setBoolean(6, r.isAvailable());  
					pstmt.setInt(7, r.getAdminId());  
					pstmt.setString(8, r.getImagePath());  
					status = pstmt.executeUpdate();  
				} catch (Exception e) {  
					e.printStackTrace();  
				}  
				return status;  
			}  
			// UPDATE RESTAURANT (you can add SQL later)  
			@Override  
			public void updateRestaurant() {  
			}  
			//DELETE RESTAURANT  
			@Override  
			public void deleteRestaurant() {  
			}  
			// FETCH ALL RESTAURANTS  
			@Override  
			public ArrayList<Restaurant> fetchAllRestaurant() {  
				restaurantList.clear();  
				try {  
					stmt = con.createStatement();  
					res = stmt.executeQuery(FETCH_ALL_RESTAURANT);  
					restaurantList = extractResultSet(res);  
				} catch (Exception e) {  
					e.printStackTrace();  
				}  
				return restaurantList;  
			}  
			// GET RESTAURANT BY ID  
			@Override  
			public Restaurant getRestaurantById(int restaurantId) {  
				Restaurant restaurant = null;  
				try {  
					pstmt = con.prepareStatement(GET_RESTAURANT_BY_ID);  
					pstmt.setInt(1, restaurantId);  
					res = pstmt.executeQuery();  
					if (res.next()) {  
						restaurant = new Restaurant(  
								res.getInt("restaurantId"),  
								res.getString("restaurantName"),  
								res.getInt("deliveryTime"),  
								res.getString("cuisineType"),  
								res.getString("address"),  
								res.getFloat("rating"),  
								res.getBoolean("isAvailable"),  
								res.getInt("adminId"),  
								res.getString("imagePath")  
								);  
					}  
				} catch (Exception e) {  
					e.printStackTrace();  
				}  
				return restaurant;  
			}  
			// RESULTSET → OBJECT CONVERSION  
			private ArrayList<Restaurant> extractResultSet(ResultSet res) {  
				try {  
					while (res.next()) {  
						Restaurant r = new Restaurant(  
								res.getInt("restaurantId"),  
								res.getString("restaurantName"),  
								res.getInt("deliveryTime"),  
								res.getString("cuisineType"),  
								res.getString("address"),  
								res.getFloat("rating"),  
								res.getBoolean("isAvailable"),  
								res.getInt("adminId"),  
								res.getString("imagePath")  
								);  
						restaurantList.add(r);  
					}  
				} catch (Exception e) {  
					e.printStackTrace();  
				}  
				return restaurantList;  
			}  
}