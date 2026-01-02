package com.tap.DAOImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.Restaurant_DAO;
import com.tap.model.Restaurant;
import com.tap.model.userold;
import com.tap.util.GetConnection;

public class Restaurant_DAOImp implements Restaurant_DAO {
	String insert_restaurant="INSERT INTO `restaurantdao` (`name`,`cusineType`,`deliveryTime`,`address`,`adminUserId`,`rating`,`isActive`,`imagePath`) VALUES(?,?,?,?,?,?,?,?)";
	String get_restaurant="SELECT * FROM `restaurantdao` WHERE `restaurantId`=?";
	String delete_restaurant="DELETE FROM `restaurantdao` WHERE `restaurantId`=?";
	String update_restaurant="UPDATE `restaurantdao` SET `address`= ?,`isActive`=? Where `restaurantId`=?";
	String getAll_restaurant="SELECT * FROM `restaurantdao` ";
	
	@Override
	public void insertRestaurant(Restaurant restaurant) {
		   Connection connection=GetConnection.getConnection();
			
			try {
				PreparedStatement prepareStatement=connection.prepareStatement(insert_restaurant);
				prepareStatement.setString(1,restaurant.getName());
				prepareStatement.setString(2,restaurant.getCusineType());
				prepareStatement.setString(3,restaurant.getDeliveryTime());
				prepareStatement.setString(4,restaurant.getAddress());
				prepareStatement.setInt(5,restaurant.getAdminUserId());
				prepareStatement.setString(6,restaurant.getRating());
				prepareStatement.setString(7,restaurant.getIsActive());
				prepareStatement.setString(8,restaurant.getImagePath());
				prepareStatement.executeUpdate();
				
				
				
			} catch (SQLException e) {
				e.printStackTrace();
			}	
	}

	@Override
	public Restaurant getRestaurant(int restaurantid) {
		 Connection connection=GetConnection.getConnection();
		 Restaurant restaurant=null;
		 try {
			PreparedStatement prepareStatement=connection.prepareStatement(get_restaurant);
			prepareStatement.setInt(1,restaurantid);
			ResultSet resultSet=prepareStatement.executeQuery();
			
			while(resultSet.next()) {
				int restaurantId=resultSet.getInt("restaurantId");
				String name=resultSet.getString("name");
				String cusineType=resultSet.getString("cusineType");
				String deliveryTime=resultSet.getString("deliveryTime");
				String address=resultSet.getString("address");
				int adminUserId=resultSet.getInt("adminUserId");
				String rating=resultSet.getString("rating");
				String isActive=resultSet.getString("isActive");
				String imagePath=resultSet.getString("imagePath");
				restaurant=new  Restaurant(restaurantId,name,cusineType,deliveryTime,address,adminUserId,rating,isActive,imagePath);
				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return restaurant;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		 Connection connection=GetConnection.getConnection();
			
			try {
				PreparedStatement prepareStatement=connection.prepareStatement(update_restaurant);
				prepareStatement.setString(1,restaurant.getAddress());
				prepareStatement.setString(2,restaurant.getIsActive());
				prepareStatement.setInt(3,restaurant.getRestaurantId());
				prepareStatement.executeUpdate();
			} catch (SQLException e) {
				e.printStackTrace();
			}	
		
	}

	@Override
	public void deleteRestaurant(int restaurant_id) {
		Restaurant restaurant=null;
		Connection connection=GetConnection.getConnection();
		 try {
			PreparedStatement prepareStatement=connection.prepareStatement(delete_restaurant);
			prepareStatement.setInt(1,restaurant_id);
			prepareStatement.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Restaurant> getAllRestaurants() {
		 List<Restaurant> restaurantList=new ArrayList<>();
		 Connection connection=GetConnection.getConnection();
		 try {
				PreparedStatement prepareStatement=connection.prepareStatement(getAll_restaurant);
				ResultSet res=prepareStatement.executeQuery();
				while(res.next()) {
					Restaurant restaurant=new Restaurant();
					restaurant.setRestaurantId(res.getInt("restaurantId"));
					restaurant.setName(res.getString("name"));
					restaurant.setCusineType(res.getString("cusineType"));
					restaurant.setDeliveryTime(res.getString("deliveryTime"));
					restaurant.setAddress(res.getString("address"));
					restaurant.setAdminUserId(res.getInt("adminUserId"));
					restaurant.setRating(res.getString("rating"));
					restaurant.setIsActive(res.getString("isActive"));
					restaurant.setImagePath(res.getString("imagePath"));
					restaurantList.add(restaurant);
				}
		 }
			
		 catch(SQLException e) {
					e.printStackTrace();
				}
				

		return restaurantList;
	}


}
