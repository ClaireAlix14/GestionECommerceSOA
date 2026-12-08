package fr.insa.orderManagementMS.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import fr.insa.orderManagementMS.model.Order;
import fr.insa.orderManagementMS.model.OrderItem;
import fr.insa.orderManagementMS.model.OrderStatus;

@RestController
public class OrderRessource {
	
    private static Map<Integer, Order> ordersDB = new HashMap<>();
    private static Map<Integer, OrderItem> orderItemsDB = new HashMap<>();

    private RestTemplate restTemplate = new RestTemplate();

    // URLs des autres microservices
    private final String CLIENT_MS_URL = "http://localhost:8081/clients/";
    private final String INVENTORY_MS_URL = "http://localhost:8083/stocks/";

  
    static {
        ordersDB.put(1, new Order(1, 1, LocalDate.now(), 14.0f, OrderStatus.PAYEE));
        orderItemsDB.put(1, new OrderItem(1, 1, 101, 2));
        orderItemsDB.put(2, new OrderItem(2, 1, 102, 1));
    }

	@GetMapping("/orders/count")
	public int ordersNumber() {
		return 1500; 
	}
	
	@GetMapping("/orders/{id}")
	public Order infosOrder(@PathVariable int id) {
		Order order = ordersDB.get(id);
		return order;
	}
	
	@GetMapping(value = "/orders", produces = MediaType.APPLICATION_JSON_VALUE)
	public List<Order> getAllOrders(){
		return new ArrayList<>(ordersDB.values());
	}
	
	@GetMapping(value = "/orders/pending", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Order> getPendingOrders() {
        List<Order> pending = new ArrayList<>();
        for (Order o : ordersDB.values()) {
            if (OrderStatus.EN_ATTENTE_STOCK.equals(o.getStatus())) {
                pending.add(o);
            }
        }
        return pending;
    }
	
	
	// Creer une commande
	@PostMapping(value = "/orders", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public void createOrder(@RequestBody Order newOrder) {
		restTemplate.getForObject(CLIENT_MS_URL + newOrder.getClientId(), Object.class);
		if (newOrder.getDate() == null) {
            newOrder.setDate(LocalDate.now());
        }
        if (newOrder.getStatus() == null) {
            newOrder.setStatus(OrderStatus.VALIDEE);
        }

        ordersDB.put(newOrder.getId(), newOrder);
	}
	
	// Mettre à jour une commande
    @PutMapping(value = "/orders/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public void updateOrder(@PathVariable int id, @RequestBody Order updatedOrder) {
        updatedOrder.setId(id);
        ordersDB.put(id, updatedOrder);
    }
    
    // Supprimer une commande
    @DeleteMapping(value = "/orders/{id}")
    public void deleteOrder(@PathVariable int id) {
        ordersDB.remove(id);
        orderItemsDB.values().removeIf(item -> item.getOrderId() == id);
    }
	
    
    // Articles d'une commande
    @GetMapping(value = "/orders/{orderId}/items", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<OrderItem> getOrderItems(@PathVariable int orderId) {
        List<OrderItem> items = new ArrayList<>();
        for (OrderItem item : orderItemsDB.values()) {
            if (item.getOrderId() == orderId) {
                items.add(item);
            }
        }
        return items;
    }
    
    
}

