package com.tap.model;

public class CartItem {
	private String name;
	private int quantity;
	private double price;
	private int itemId;

	
	public CartItem() {
		}

	public CartItem(String name, int quantity, double price, int itemId) {
		super();
		this.name = name;
		this.quantity = quantity;
		this.price = price;
		this.itemId = itemId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getItemId() {
		return itemId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

	

	@Override
	public String toString() {
		return "CartItem [name=" + name + ", quantity=" + quantity + ", price=" + price + ", itemId=" + itemId
				+  "]";
	}
	
	
}
