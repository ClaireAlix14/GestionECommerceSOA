package fr.insa.orderManagementMS.model;

import java.time.LocalDate;

public class Order {
	
	private int id;
	private int clientId;
	private LocalDate date;
	private float price;
	private OrderStatus status;
	
	public Order() {
		super();
	}
	
	public Order(int id, int clientId, LocalDate date, float price, OrderStatus status) {
		super();
		this.id = id;
		this.clientId = clientId;
		this.date = date;
		this.price = price;
		this.status = status;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public int getClientId() {
		return clientId;
	}
	public void setClientId(int clientId) {
		this.clientId = clientId;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
}


