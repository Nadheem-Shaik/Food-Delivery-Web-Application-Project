package com.tap.daoimpl;  
import java.sql.Connection;  
import java.sql.DriverManager;  
import java.sql.PreparedStatement;  
import java.sql.ResultSet;  
import java.sql.SQLException;  
import java.sql.Statement;  
import java.util.ArrayList;  
import com.tap.dao.UserDAO;  
import com.tap.model.User;  
public class UserDAOImpl implements UserDAO{  
	ArrayList<User> userlist = new ArrayList<User>();  
	int status = 0;  
	String insert = "insert into user (user_name,email,phone_number,password,address) values(?,?,?,?,?)";  
			String select = "select * from user";  
	String getByEmail = "select * from user where email = ?";  
	private Connection con=null;  
	private PreparedStatement pstmt= null;  
	private Statement stmt=null;  
	private ResultSet res=null;  
	public UserDAOImpl() {  
		try {  
			Class.forName("com.mysql.cj.jdbc.Driver");  
			System.out.println("Driver Loaded");  
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/project1","root","Nadheem@35");  
			System.out.println("Connection did");  
		}catch(Exception e) {  
			e.printStackTrace();  
		}  
	}  
	@Override  
	public int addUser(User u) {  
		try {  
			pstmt = con.prepareStatement(insert);  
			pstmt.setString(1,u.getUserName());  
			pstmt.setString(2, u.getEmail());  
			pstmt.setString(3, u.getPhoneNumber());  
			pstmt.setString(4, u.getPassword());  
			pstmt.setString(5, u.getAddress());  
			status = pstmt.executeUpdate();  
		}catch(Exception e) {  
			e.printStackTrace();  
		}  
		return status;  
	}  
	@Override  
	public void updateUser() {  
		// TODO Auto-generated method stub  
	}  
	@Override  
	public void deleteUser() {  
		// TODO Auto-generated method stub  
	}  
	@Override  
	public ArrayList<User> fetchAllUser() {  
		try {  
			stmt = con.createStatement();  
			res = stmt.executeQuery(select);  
			userlist = extractAllUser(res);  
		}catch(Exception e) {  
			e.printStackTrace();  
		}  
		return userlist;  
	}  
	@Override  
	public User fetchUserByEmail(String email) {  
		User user = null;  
		try {  
			pstmt = con.prepareStatement(getByEmail);  
			pstmt.setString(1, email);  
			res = pstmt.executeQuery();  
			while(res.next()) {  
				user = new User(res.getInt("user_id"),  
						res.getString("user_name"),  
						res.getString("email"),  
						res.getString("phone_number"),  
						res.getString("password"),  
						res.getString("address"));  
			}  
		}catch(Exception e) {  
			e.printStackTrace();  
		}  
		return user;  
	}  
	public ArrayList<User> extractAllUser(ResultSet res) throws SQLException {  
		while(res.next()) {  
			userlist.add(new User(res.getInt("user_id"),  
					res.getString("user_name"),  
					res.getString("email"),  
					res.getString("phone_number"),  
					res.getString("password"),  
					res.getString("address")));  
		}  
		return userlist;  
	}  
}