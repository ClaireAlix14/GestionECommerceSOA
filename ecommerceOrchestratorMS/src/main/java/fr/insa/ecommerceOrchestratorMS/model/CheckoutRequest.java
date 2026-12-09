package fr.insa.ecommerceOrchestratorMS.model;

import java.util.List;

public class CheckoutRequest {
    private OrderDTO order;
    private List<OrderItemDTO> items;

    public CheckoutRequest() {}

    public OrderDTO getOrder() { return order; }
    public void setOrder(OrderDTO order) { this.order = order; }
    public List<OrderItemDTO> getItems() { return items; }
    public void setItems(List<OrderItemDTO> items) { this.items = items; }
}