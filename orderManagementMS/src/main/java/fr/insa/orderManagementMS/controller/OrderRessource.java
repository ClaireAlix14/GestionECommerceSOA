package fr.insa.orderManagementMS.controller;

import java.time.LocalDate;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import fr.insa.orderManagementMS.model.Order;

@RestController
public class OrderRessource {
	
	// Simulation des 2 tables en mémoire
    private static Map<Integer, Order> ordersDB = new HashMap<>();
    private static Map<Integer, OrderItem> orderItemsDB = new HashMap<>();

    private RestTemplate restTemplate = new RestTemplate();

    // URLs des autres microservices
    private final String CLIENT_MS_URL = "http://localhost:8081/clients/";
    private final String INVENTORY_MS_URL = "http://localhost:8083/stocks/";

  
    static {
        ordersDB.put(1, new Order(1, 1, LocalDate.now(), 14.0, "Payée"));
        orderItemsDB.put(1, new OrderItem(1, 1, 101, 2));
        orderItemsDB.put(2, new OrderItem(2, 1, 102, 1));
    }

	@GetMapping("/orders")
	public int ordersNumber() {
		return 1500; 
	}
	
	@GetMapping("/orders/{id}")
	public Order infosOrder(@PathVariable int id) {
		Order order = new Order(id, 2,LocalDate.now() ,(float) 14.0, "Payée");
		return order;
	}
	
	@GetMapping(value="/{id}")
}

