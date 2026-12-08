package fr.insa.orderManagementMS.model;

import java.time.LocalDate;

public class Order {
	
	private int id;
	private int clientId;
	private LocalDate date;
	private float prix;
	private OrderStatus status;
	
	public Order() {
		super();
	}
	
	public Order(int id, int clientId, LocalDate date, float prix, OrderStatus status) {
		super();
		this.id = id;
		this.clientId = clientId;
		this.date = date;
		this.prix = prix;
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
	public float getPrix() {
		return prix;
	}
	public void setPrix(float prix) {
		this.prix = prix;
	}
	

	
}


