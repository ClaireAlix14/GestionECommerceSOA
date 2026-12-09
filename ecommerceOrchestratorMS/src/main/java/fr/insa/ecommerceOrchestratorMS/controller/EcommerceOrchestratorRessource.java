package fr.insa.ecommerceOrchestratorMS.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class EcommerceOrchestratorRessource {
	
	@SuppressWarnings("removal")
	private RestTemplate restTemplate = new RestTemplate();
	
	private final String CLIENT_URL = "http://localhost:8081/clients/";
    private final String ORDER_BASE_URL = "http://localhost:8082";
    private final String INVENTORY_URL = "http://localhost:8083/stocks/";
}
