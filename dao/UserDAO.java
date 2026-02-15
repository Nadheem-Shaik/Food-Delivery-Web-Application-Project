package com.tap.dao;  
import java.util.ArrayList;  
import com.tap.model.User;  
public interface UserDAO {  
	int addUser(User u);  
	void updateUser();  
	void deleteUser();  
	ArrayList<User> fetchAllUser();  
	User fetchUserByEmail(String email);  
}