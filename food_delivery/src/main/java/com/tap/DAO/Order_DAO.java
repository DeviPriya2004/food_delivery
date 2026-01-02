package com.tap.DAO;

import java.util.List;

import com.tap.model.Order;

public interface Order_DAO {
	
	int insertOrder(Order order);
	Order getOrder(int orderId);
	void updateOrder(Order order);
	void deleteOrder(int OrderId);
	List<Order> getAllOrders();
}
