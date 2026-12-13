// OrderDTO.java
package fr.insa.ecommerceOrchestratorMS.model;

import java.time.LocalDate;

public class OrderDTO {
    private int id;
    private int clientId;
    private LocalDate date;
    private float price;
    private OrderStatus status;

    public OrderDTO() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}