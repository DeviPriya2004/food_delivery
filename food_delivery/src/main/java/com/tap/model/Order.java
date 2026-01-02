package com.tap.model;

import java.sql.Timestamp;

public class Order {
	private int orderId;
	private int userId;
	private int restaurantId;
	private Timestamp orderDate;
	private double totalAmount;
	private String status;
	private String paymentMode;
	private String address;
	public Order() {
	}
	public Order(int userId, int restaurantId,double totalAmount, String status,String paymentMode,String address) {
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMode = paymentMode;
		this.address=address;
	}
	public Order(int orderId, int userId, int restaurantId, Timestamp orderDate, double totalAmount, String status,
			String paymentMode,String address) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderDate = orderDate;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMode = paymentMode;
		this.address=address;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getRestaurantId() {
		return restaurantId;
	}
	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}
	public Timestamp getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(Timestamp orderDate) {
		this.orderDate = orderDate;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentModel) {
		this.paymentMode = paymentMode;
	}
	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId + ", orderDate="
				+ orderDate + ", totalAmount=" + totalAmount + ", status=" + status + ", paymentMode=" + paymentMode
				+", address=" + address +"]";
	}
	
	
	
	/*private static final String url = "jdbc:mysql://localhost:3307/order";
	private static final String username="root";
	private static final String password="Devi@2004";
	private static final String insert_query="INSERT INTO `orders` (`order_id`,`price`,`ordered_item`,`discount`) values(?,?,?,?)";
	public static void main(String[] args) {
		Connection connection=null;
		PreparedStatement pstmt=null;
		Scanner scan=new Scanner(System.in);
		String option=null;
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection(url,username,password);
			pstmt=connection.prepareStatement(insert_query);
			do {
			System.out.println("Enter id");
			int id=scan.nextInt();
			System.out.println("Enter price");
			int price=scan.nextInt();
			System.out.println("Enter item");
			String item=scan.next();
			System.out.println("Enter discount");
			double discount=scan.nextDouble();
			pstmt.setInt(1, id);
			pstmt.setInt(2, price);
			pstmt.setString(3, item);
			pstmt.setDouble(4, discount);
			pstmt.addBatch();
			System.out.println("do you want enter more(yes/no)");
			option=scan.next();
			}while(option.equalsIgnoreCase("yes"));
			int[] res=pstmt.executeBatch();
			for(int i=0;i<res.length;i++) {
				System.out.println(res[i]);
			}
			
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}*/
	
	
}
