package com.tap.DAOImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.Order_DAO;
import com.tap.model.Menu;
import com.tap.model.Order;
import com.tap.util.GetConnection;

public class Order_DAOImp implements Order_DAO {
	String insertQuery="INSERT INTO `orderdao`(`userId`,`restaurantId`,`orderDate`,`totalAmount`,`status`,`paymentMode`,`address`) VALUES (?,?,?,?,?,?,?)";
	String getQuery="SELECT * FROM `orderdao` WHERE `orderId`=?";
	String updateQuery="UPDATE `orderdao` set `totalAmount`=?,`status`=? WHERE `orderId`=? ";
	String deleteQuery="DELETE FROM `orderdao` WHERE `orderId`=?";
	String getAllQuery="SELECT * FROM `orderdao`";

	@Override
	public int insertOrder(Order order) {
		int orderId=0;
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(insertQuery,Statement.RETURN_GENERATED_KEYS);
			prepareStatement.setInt(1, order.getUserId());
			prepareStatement.setInt(2, order.getRestaurantId());
			prepareStatement.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
			prepareStatement.setDouble(4, order.getTotalAmount());
			prepareStatement.setString(5, order.getStatus());
			prepareStatement.setString(6, order.getPaymentMode());
			prepareStatement.setString(7, order.getAddress());
			int affectedRows=prepareStatement.executeUpdate();
			if(affectedRows==0) {
				throw new SQLException("Creating order failed,no rows affected");
			}
			try(ResultSet generatedKeys=prepareStatement.getGeneratedKeys()) {
				if(generatedKeys.next()) {
					orderId=generatedKeys.getInt(1);
				}
				else {
					throw new SQLException("Creating order failed,no id obtained");
				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return orderId;
	}

	@Override
	public Order getOrder(int orderId) {
		Connection connection=GetConnection.getConnection();
		Order order=null;
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(getQuery);
			prepareStatement.setInt(1,orderId);
			ResultSet result=prepareStatement.executeQuery();
			while(result.next()) {
				int orderid=result.getInt("orderId");
				int userId=result.getInt("userId");
				int restaurantId=result.getInt("restaurantId");
				Timestamp orderDate=result.getTimestamp("orderDate");
				double totalAmount=result.getDouble("totalAmount");
				String status=result.getString("status");
				String paymentMode=result.getString("paymentMode");
				String address=result.getString("address");

				order=new Order(orderid,userId,restaurantId,orderDate,totalAmount,status,paymentMode,address);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return order;
	}

	@Override
	public void updateOrder(Order order) {
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(updateQuery);
			prepareStatement.setDouble(1,order.getTotalAmount());
			prepareStatement.setString(2,order.getStatus());
			prepareStatement.setInt(3,order.getOrderId());
			prepareStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteOrder(int OrderId) {
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(deleteQuery);
			prepareStatement.setInt(1,OrderId);
			prepareStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Order> getAllOrders() {
		List<Order> orderList=new ArrayList();
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(getAllQuery);
			ResultSet result=prepareStatement.executeQuery();
			while(result.next()) {
				Order order=new Order();
				order.setOrderId(result.getInt("orderId"));
				order.setUserId(result.getInt("userId"));
				order.setRestaurantId(result.getInt("restaurantId"));
				order.setOrderDate(result.getTimestamp("orderDate"));
				order.setTotalAmount(result.getDouble("totalAmount"));
				order.setStatus(result.getString("status"));
				order.setPaymentMode(result.getString("paymentMode"));
				order.setAddress(result.getString("Address"));
				orderList.add(order);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orderList;
	}
}

	

	
		

