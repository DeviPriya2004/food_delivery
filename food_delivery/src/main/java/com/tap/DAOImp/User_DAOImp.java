package com.tap.DAOImp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.User_DAO;
import com.tap.model.userold;
import com.tap.util.GetConnection;

public class User_DAOImp implements User_DAO {
	//String insert_user="INSERT INTO `userdao` (`name`,`password`,`email`,`phone`,`address`,`role`,`createdDate`,`lastLoginTime`) VALUES(?,?,?,?,?,?,?,?)";
	String insert_user="INSERT INTO `userdao` (`name`,`password`,`email`,`phone`,`address`) VALUES(?,?,?,?,?)";
	String get_user="SELECT * FROM `userdao` WHERE `user_id`=?";
	String delete_user="DELETE FROM `userdao` WHERE `user_id`=?";
	String update_user="UPDATE `userdao` SET `password`= ?,`email`=?,`address`=?,`role`=? Where `user_id`=?";
	String getAll_user="SELECT * FROM `userdao` ";

	@Override
	public int insertUser(userold user) {
          Connection connection=GetConnection.getConnection();
          int result=0;
		
		try {
//			PreparedStatement prepareStatement=connection.prepareStatement(insert_user);
//			prepareStatement.setString(1,user.getName());
//			prepareStatement.setString(2,user.getPassword());
//			prepareStatement.setString(3,user.getEmail());
//			prepareStatement.setInt(4,user.getPhone());
//			prepareStatement.setString(5,user.getAddress());
//			prepareStatement.setString(6,user.getRole());
//			prepareStatement.setTimestamp(7,new Timestamp(System.currentTimeMillis()));
//			prepareStatement.setTimestamp(8,new Timestamp(System.currentTimeMillis()));
//			prepareStatement.executeUpdate();
			
			PreparedStatement prepareStatement=connection.prepareStatement(insert_user);
			prepareStatement.setString(1,user.getName());
			prepareStatement.setString(2,user.getPassword());
			prepareStatement.setString(3,user.getEmail());
			prepareStatement.setInt(4,user.getPhone());
			prepareStatement.setString(5,user.getAddress());
			result=prepareStatement.executeUpdate();
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		return result;
	}
	
	@Override
	public userold getUser(int user_id) {
		 Connection connection=GetConnection.getConnection();
		 userold user=null;
		 try {
			PreparedStatement prepareStatement=connection.prepareStatement(get_user);
			prepareStatement.setInt(1,user_id);
			ResultSet resultSet=prepareStatement.executeQuery();
			
			while(resultSet.next()) {
				int id=resultSet.getInt("user_id");
				String name=resultSet.getString("name");
				String password=resultSet.getString("password");
				String email=resultSet.getString("email");
				int phone=resultSet.getInt("phone");
				String address=resultSet.getString("address");
				String role=resultSet.getString("role");
				Timestamp createdDate=resultSet.getTimestamp("createdDate");
				Timestamp lastLoginTime=resultSet.getTimestamp("lastLoginTime");
				user=new userold(id,name,password,email,phone,address,role,createdDate,lastLoginTime);
				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		 return user;
	}
	
	@Override
	public String getUser(String email) {
		Connection connection=GetConnection.getConnection();
		String password1=null;
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(get_user);
			prepareStatement.setString(1,email);
			ResultSet result=prepareStatement.executeQuery();
			while(result.next()){
				password1=result.getString("password");
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return password1;
	}
	
	
	@Override
	public void updateUser(userold user) {
          Connection connection=GetConnection.getConnection();
		
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(update_user);
			prepareStatement.setString(1,user.getPassword());
			prepareStatement.setString(2,user.getEmail());
			prepareStatement.setString(3,user.getAddress());
			prepareStatement.setString(4,user.getRole());
			prepareStatement.setInt(5,user.getUser_id());
			prepareStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
	}

	@Override
	public void deleteUser(int user_id) {
		userold user=null;
		Connection connection=GetConnection.getConnection();
		 try {
			PreparedStatement prepareStatement=connection.prepareStatement(delete_user);
			prepareStatement.setInt(1,user_id);
			prepareStatement.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	
	@Override
	public List<userold> getAllUsers() {
		 List<userold> userList=new ArrayList<>();
		 Connection connection=GetConnection.getConnection();
		 try {
				PreparedStatement prepareStatement=connection.prepareStatement(getAll_user);
				ResultSet res=prepareStatement.executeQuery();
				while(res.next()) {
					userold user=new userold();
					user.setUser_id(res.getInt("user_id"));
					user.setName(res.getString("name"));
					user.setPassword(res.getString("password"));
					user.setEmail(res.getString("email"));
					user.setPhone(res.getInt("phone"));
					user.setAddress(res.getString("address"));
					user.setRole(res.getString("role"));
					user.setCreatedDate(res.getTimestamp("createdDate"));
					user.setLastLoginTime(res.getTimestamp("lastLoginTime"));
					userList.add(user);
				}
		 }
				catch(SQLException e) {
					e.printStackTrace();
				}
				

		return userList;
	}


	

}
