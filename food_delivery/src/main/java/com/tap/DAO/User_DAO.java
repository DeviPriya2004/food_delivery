package com.tap.DAO;

import java.util.List;

import com.tap.model.userold;

public interface User_DAO {
	
	//void insertUser(User user);
	int insertUser(userold user);
	userold getUser(int user_id);
	void updateUser(userold user);
	void deleteUser(int user_id);
	List<userold> getAllUsers();
	public String getUser(String email);
}
