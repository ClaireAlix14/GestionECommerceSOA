package fr.insa.ecommerceOrchestratorMS.model;

import java.time.LocalDate;
import java.util.List;

public class FullOrderDetails {
    private int orderId;
    private LocalDate date;
    private float totalPrice;
    private OrderStatus status;
    private ClientDTO client;
    private List<ProductDTO> orderedProducts;

    public FullOrderDetails() {}

    public FullOrderDetails(int orderId, LocalDate date, float totalPrice, OrderStatus status, ClientDTO client, List<ProductDTO> orderedProducts) {
        this.orderId = orderId;
        this.date = date;
        this.totalPrice = totalPrice;
        this.status = status;
        this.client = client;
        this.orderedProducts = orderedProducts;
    }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public float getTotalPrice() { return totalPrice; }
    public void setPrixTotal(float totalPrice) { this.totalPrice = totalPrice; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public ClientDTO getClient() { return client; }
    public void setClient(ClientDTO client) { this.client = client; }
    public List<ProductDTO> getOrderedProducts() { return orderedProducts; }
    public void setOrderedProducts(List<ProductDTO> orderedProducts) { this.orderedProducts = orderedProducts; }
}