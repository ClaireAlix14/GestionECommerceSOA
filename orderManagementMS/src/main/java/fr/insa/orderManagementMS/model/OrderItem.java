package fr.insa.orderManagementMS.model;

public class OrderItem {
	
	private int id;
    private int orderId; // Clé étrangère vers Order
    private int itemId;  // ID de l'article dans inventoryManagementMS
    private int quantity;
    
    public OrderItem() {
    	super();
    }
    
    public OrderItem(int id, int orderId, int itemId, int quantite) {
		super();
		this.id = id;
		this.orderId = orderId;
		this.itemId = itemId;
		this.quantity = quantity;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getItemId() {
		return itemId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantite(int quantity) {
		this.quantity = quantity;
	}
    
    
}


