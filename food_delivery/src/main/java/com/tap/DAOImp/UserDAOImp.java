package com.tap.DAOImp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.tap.DAO.UserDAO;
import com.tap.model.userold;
import com.tap.model.User;

public class UserDAOImp implements UserDAO {
  private static final String url = "jdbc:mysql://localhost:3307/registrationdetails";
  private static final String userName = "root";
  private static final String password = "Devi@2004";
  String insert_user="INSERT INTO `userregistration`(`name`,`email`,`password`,`phonenumber`,`address`) values(?,?,?,?,?)";
  String get_user="SELECT `password` FROM `userregistration` WHERE `email`=?";
	@Override
	public int addUser(User user) {
		int result=0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection(url,userName,password);
			PreparedStatement prepareStatement=connection.prepareStatement(insert_user);
			prepareStatement.setString(1, user.getName());
			prepareStatement.setString(2, user.getEmail());
			prepareStatement.setString(3, user.getPassword());
			prepareStatement.setLong(4, user.getPhoneNumber());
			prepareStatement.setString(5, user.getAddress());
			result=prepareStatement.executeUpdate();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;
	}
	@Override
	public String getUser(String email) {
		String password1=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection(url,userName,password);
			PreparedStatement prepareStatement=connection.prepareStatement(get_user);
			prepareStatement.setString(1,email);
			ResultSet result=prepareStatement.executeQuery();
			while(result.next()){
				password1=result.getString("password");
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return password1;
	}


}
