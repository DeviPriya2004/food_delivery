package com.tap.DAO;

import java.util.List;

import com.tap.model.OrderItem;

public interface OrderItem_DAO {
	void insertOrderItem(OrderItem orderItem);
	OrderItem getOrderItem(int orderItemId);
	void updateOrderItem(OrderItem orderItem);
	void deleteOrderItem(int orderItemId);
	List<OrderItem> getAllOrderItem();

}

