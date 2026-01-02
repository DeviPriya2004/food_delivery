package com.tap.DAOImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.Menu_DAO;
import com.tap.model.Menu;
import com.tap.util.GetConnection;

public class Menu_DAOImp implements Menu_DAO{
	String insertMenu="INSERT INTO `menudao` (`restaurantId`,`itemName`,`description`,`price`,`isAvailable`,`imagePath`) VALUES (?,?,?,?,?,?)";
	String getMenu="SELECT * FROM `menudao` WHERE `menuId`=?";
	String updateMenu="UPDATE `menudao` set `itemName`=?,`description`=?,`price`=? WHERE `menuId`=?";
	String deleteMenu="DELETE FROM `menudao` WHERE `menuId`=?";
	String getAllMenu="SELECT * FROM `menudao`";
	String getMenuRestaurantId="SELECT * FROM `menudao` WHERE `restaurantId`=?";

	@Override
	public void insertMenu(Menu menu) {
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(insertMenu);
			prepareStatement.setInt(1,menu.getRestaurantId());
			prepareStatement.setString(2,menu.getItemName());
			prepareStatement.setString(3,menu.getDescription());
			prepareStatement.setInt(4,menu.getPrice());
			prepareStatement.setString(5,menu.getIsAvailabe());
			prepareStatement.setString(6,menu.getImagePath());
			prepareStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public Menu getMenu(int menuId) {
		Connection connection=GetConnection.getConnection();
		Menu menu=null;
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(getMenu);
			prepareStatement.setInt(1,menuId);
			ResultSet result=prepareStatement.executeQuery();
			while(result.next()) {
				int menuid=result.getInt("menuId");
				int restaurantId=result.getInt("restaurantId");
				String itemName=result.getString("itemName");
				String description=result.getString("description");
				int price=result.getInt("price");
				String isAvailable=result.getString("isAvailable");
				String imagePath=result.getString("imagePath");

				menu=new Menu(menuid,restaurantId,itemName,description,price,isAvailable,imagePath);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return menu;
	}

	@Override
	public void updateMenu(Menu menu) {
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(updateMenu);
			prepareStatement.setString(1,menu.getItemName());
			prepareStatement.setString(2,menu.getDescription());
			prepareStatement.setInt(3,menu.getPrice());
			prepareStatement.setInt(4,menu.getMenuId());
			prepareStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteMenu(int menuId) {
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(deleteMenu);
			prepareStatement.setInt(1,menuId);
			prepareStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<Menu> getAllMenus() {
		
	
		List<Menu> menuList=new ArrayList();
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(getAllMenu);
			ResultSet result=prepareStatement.executeQuery();
			while(result.next()) {
				Menu menu=new Menu();
				menu.setMenuId(result.getInt("menuId"));
				menu.setRestaurantId(result.getInt("restaurantId"));
				menu.setItemName(result.getString("itemName"));
				menu.setDescription(result.getString("description"));
				menu.setPrice(result.getInt("price"));
				menu.setIsAvailabe(result.getString("isAvailable"));
				menu.setImagePath(result.getString("imagePath"));
				menuList.add(menu);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return menuList;
	}

	@Override
	public List<Menu> getMenuByRestaurantId(int restaurantId) {
		List<Menu> menuList=new ArrayList();
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(getMenuRestaurantId);
			prepareStatement.setInt(1,restaurantId);
			ResultSet result=prepareStatement.executeQuery();
			while(result.next()) {
				Menu menu=new Menu();
				menu.setMenuId(result.getInt("menuId"));
				menu.setRestaurantId(result.getInt("restaurantId"));
				menu.setItemName(result.getString("itemName"));
				menu.setDescription(result.getString("description"));
				menu.setPrice(result.getInt("price"));
				menu.setIsAvailabe(result.getString("isAvailable"));
				menu.setImagePath(result.getString("imagePath"));
				menuList.add(menu);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return menuList;
	}

}


