package com.tap.daoimpl;  
import java.sql.Connection;  
import java.sql.DriverManager;  
import java.sql.PreparedStatement;  
import java.sql.ResultSet;  
import java.sql.Statement;  
import java.util.ArrayList;  
import com.tap.dao.MenuDAO;  
import com.tap.model.Menu;  
public class MenuDAOImpl implements MenuDAO {  
	private Connection con = null;  
	private PreparedStatement pstmt = null;  
	private Statement stmt = null;  
	private ResultSet res = null;  
	private int status = 0;  
	ArrayList<Menu> menulist = new ArrayList<>();  
	// SQL Queries  
	private static final String ADD_MENU = "INSERT INTO menu (restaurantId, menuName, price, description, isAvailable, imagePath) VALUES (?,?,?,?,?,?)";  
			private static final String FETCH_ALL_MENU =  
			"SELECT * FROM menu";  
	private static final String GET_MENU_BY_ID =  
			"SELECT * FROM menu WHERE restaurantId = ?";  
	private static final String UPDATE_MENU =  "UPDATE menu SET menuName=?, price=?, description=?, isAvailable=?, imagePath=? WHERE menuId=?";  
					private static final String DELETE_MENU =  
					"DELETE FROM menu WHERE menuId=?";  
	public MenuDAOImpl() {  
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
	// ADD MENU  
	public int addMenu(Menu m) {  
		try {  
			pstmt = con.prepareStatement(ADD_MENU);  
			pstmt.setInt(1, m.getRestaurantId());  
			pstmt.setString(2, m.getMenuName());  
			pstmt.setFloat(3, m.getPrice());  
			pstmt.setString(4, m.getDescription());  
			pstmt.setBoolean(5, m.isAvaliable());  
			pstmt.setString(6, m.getImagepath());  
			status = pstmt.executeUpdate();  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return status;  
	}  
	// FETCH ALL MENU  
	@Override  
	public ArrayList<Menu> fetchAllMenu() {  
		try {  
			stmt = con.createStatement();  
			res = stmt.executeQuery(FETCH_ALL_MENU);  
			menulist = extractResultSet(res);  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return menulist;  
	}  
	// GET MENU BY ID  
	@Override  
	public ArrayList<Menu> getMenuByRestaurantId(int restaurantId) {  
		Menu menu = null;  
		try {  
			pstmt = con.prepareStatement(GET_MENU_BY_ID);  
			pstmt.setInt(1, restaurantId);  
			res = pstmt.executeQuery();  
			while (res.next()) {  
				menu = new Menu(  
						res.getInt("menuId"),  
						res.getInt("restaurantId"),  
						res.getString("menuName"),  
						res.getFloat("price"),  
						res.getString("description"),  
						res.getBoolean("isAvailable"),  
						res.getString("imagePath"));  
				menulist.add(menu);  
			}  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return menulist;  
	}  
	// UPDATE MENU  
	@Override  
	public void updateMenu() {  
	}  
	// DELETE MENU  
	@Override  
	public void deleteMenu() {  
	}  
	// Convert ResultSet to ArrayList<Menu>  
	private ArrayList<Menu> extractResultSet(ResultSet res) {  
		try {  
			while (res.next()) {  
				Menu m = new Menu(  
						res.getInt("menuId"),  
						res.getInt("restaurantId"),  
						res.getString("menuName"),  
						res.getFloat("price"),  
						res.getString("description"),  
						res.getBoolean("isAvailable"),  
						res.getString("imagePath"));  
				menulist.add(m);  
			}  
		} catch (Exception e) {  
			e.printStackTrace();  
		}  
		return menulist;  
	}  
}