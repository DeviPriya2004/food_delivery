package com.tap.DAOImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderItem_DAO;
import com.tap.DAO.Order_DAO;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.util.GetConnection;

public class OrderItem_DAOImp implements OrderItem_DAO {
	String insert_orderItem="INSERT INTO `orderitemdao`(`orderId`,`menuId`,`totalAmount`,`quantity`) VALUES (?,?,?,?)";
	String get_orderItem="SELECT * FROM `orderitemdao` WHERE `orderItemId`=?";
	String update_orderItem="UPDATE `orderitemdao` SET `menuId`=? Where `orderItemId`=?";
	String delete_orderItem="DELETE FROM `orderitemdao` WHERE `orderItemId`=?";
	String getAll_orderItem="SELECT * FROM `orderitemdao`";

	@Override
	public void insertOrderItem(OrderItem orderItem) {
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(insert_orderItem);
			prepareStatement.setInt(1,orderItem.getOrderId());
			prepareStatement.setInt(2, orderItem.getMenuId());
			prepareStatement.setDouble(3,orderItem.getTotalAmount());
			prepareStatement.setInt(4,orderItem.getQuantity());
			prepareStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public OrderItem getOrderItem(int orderItemId) {
		Connection connection=GetConnection.getConnection();
		OrderItem orderItem=null;
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(get_orderItem);
			prepareStatement.setInt(1, orderItemId);
			ResultSet result=prepareStatement.executeQuery();
			while(result.next()) {
				int orderitemId=result.getInt("orderItemId");
				int orderId=result.getInt("orderId");
				int menuId=result.getInt("menuId");
				int totalAmount=result.getInt("totalAmount");
				int quantity=result.getInt("quantity");
				orderItem=new OrderItem(orderItemId,orderId,menuId,totalAmount,quantity);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return orderItem;
	}

	@Override
	public void updateOrderItem(OrderItem orderItem) {
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(update_orderItem);
			prepareStatement.setInt(1,orderItem.getMenuId() );
			prepareStatement.setInt(2,orderItem.getOrderItemId());
			prepareStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void deleteOrderItem(int OrderId) {
		Connection connection=GetConnection.getConnection();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(delete_orderItem);
			prepareStatement.setInt(1, OrderId);
			prepareStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public List<OrderItem> getAllOrderItem() {
		Connection connection=GetConnection.getConnection();
		List<OrderItem> orderItemList=new ArrayList();
		try {
			PreparedStatement prepareStatement=connection.prepareStatement(getAll_orderItem);
			ResultSet result=prepareStatement.executeQuery();
			while(result.next()) {
				OrderItem orderItem=new OrderItem();
				orderItem.setOrderItemId(result.getInt("orderItemId"));
				orderItem.setOrderId(result.getInt("orderId"));
				orderItem.setMenuId(result.getInt("menuId"));
				orderItem.setTotalAmount(result.getInt("totalAmount"));
				orderItem.setQuantity(result.getInt("quantity"));
				orderItemList.add(orderItem);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orderItemList;
	}

	private void While(boolean next) {
		// TODO Auto-generated method stub
		
	}

	

}
