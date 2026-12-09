// OrderItemDTO.java
package fr.insa.ecommerceOrchestratorMS.model;

public class OrderItemDTO {
    private int id;
    private int orderId;
    private int itemId;
    private int quantity;

    public OrderItemDTO() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }
    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}