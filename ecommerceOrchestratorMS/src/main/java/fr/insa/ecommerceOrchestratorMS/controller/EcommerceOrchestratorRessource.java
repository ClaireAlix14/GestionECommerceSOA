package fr.insa.ecommerceOrchestratorMS.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import fr.insa.ecommerceOrchestratorMS.model.CheckoutRequest;
import fr.insa.ecommerceOrchestratorMS.model.ClientDTO;
import fr.insa.ecommerceOrchestratorMS.model.FullOrderDetails;
import fr.insa.ecommerceOrchestratorMS.model.OrderDTO;
import fr.insa.ecommerceOrchestratorMS.model.OrderItemDTO;
import fr.insa.ecommerceOrchestratorMS.model.OrderStatus;
import fr.insa.ecommerceOrchestratorMS.model.ProductDTO;

@RestController
public class EcommerceOrchestratorRessource {
	
	@Autowired
	private RestTemplate restTemplate;
	
	private final String CLIENT_MS = "http://clientManagementMS/clients/";
    private final String ORDER_MS = "http://orderManagementMS";
    private final String INVENTORY_MS = "http://inventoryManagementMS/stocks/";
    
    @PostMapping(value = "/checkout", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> processOrder(@RequestBody CheckoutRequest request) {
        OrderDTO order = request.getOrder();
        List<OrderItemDTO> items = request.getItems();
        
        
        // Est ce que le client existe
        try {
            restTemplate.getForObject(CLIENT_MS + order.getClientId(), ClientDTO.class);
        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Erreur : Client introuvable (ID = " + order.getClientId() + ")");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Erreur : clientManagementMS (port 8081) est inaccessible.");
        }

        //Verif stock + prix commande
        boolean allAvailable = true;
        float totalPrice = 0.0f;
        		
        if (items != null) {
            for (OrderItemDTO item : items) {
            	ProductDTO product = restTemplate.getForObject(INVENTORY_MS + item.getItemId(), ProductDTO.class);
                String checkStockUrl = INVENTORY_MS + item.getItemId() + "/available/" + item.getQuantity();
                Boolean isAvailable = restTemplate.getForObject(checkStockUrl, Boolean.class);
                
                if (!Boolean.TRUE.equals(isAvailable)) {
                    allAvailable = false;
                }
                totalPrice += product.getPrice() * item.getQuantity();
            }
        }
        order.setPrice(totalPrice);
        System.out.println("PRIX CALCULE DANS ORCHESTRATOR = " + order.getPrice());
        order.setStatus(allAvailable ? OrderStatus.VALIDATED : OrderStatus.PENDING_STOCK);
        if (order.getDate() == null) {
            order.setDate(LocalDate.now());
        }
        OrderDTO createdOrder = restTemplate.postForObject(ORDER_MS + "/orders", order, OrderDTO.class);

        if (items != null && createdOrder != null) {
            for (OrderItemDTO item : items) {
                item.setOrderId(createdOrder.getId());
                restTemplate.postForObject(ORDER_MS + "/order-items", item, OrderItemDTO.class);

                if (allAvailable) {
                    String decreaseUrl = INVENTORY_MS + item.getItemId() + "/decrease/" + item.getQuantity();
                    restTemplate.put(decreaseUrl, null);
                }
            }
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(createdOrder);
    }
    
    // Recupérer les infos d'une commande + le client
    @GetMapping(value = "/orders/{id}/details", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getFullOrderDetails(@PathVariable int id) {
        try {
            OrderDTO order = restTemplate.getForObject(ORDER_MS + "/orders/" + id, OrderDTO.class);
            if (order == null) {
                return ResponseEntity.notFound().build();
            }

            OrderItemDTO[] itemsArray = restTemplate.getForObject(
                ORDER_MS + "/orders/" + id + "/items",
                OrderItemDTO[].class
            );
            List<OrderItemDTO> items = (itemsArray != null) ? Arrays.asList(itemsArray) : new ArrayList<>();

            ClientDTO client = restTemplate.getForObject(CLIENT_MS + order.getClientId(), ClientDTO.class);

            List<ProductDTO> products = new ArrayList<>();
            for (OrderItemDTO item : items) {
                ProductDTO prod = restTemplate.getForObject(INVENTORY_MS + item.getItemId(), ProductDTO.class);
                if (prod != null) {
                    prod.setQuantity(item.getQuantity());
                    products.add(prod);
                }
            }

            FullOrderDetails details = new FullOrderDetails(
                order.getId(),
                order.getDate(),
                order.getPrice(),
                order.getStatus(),
                client,
                products
            );

            return ResponseEntity.ok(details);

        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body("Erreur lors de la récupération des détails de la commande.");
        }
    }
}
