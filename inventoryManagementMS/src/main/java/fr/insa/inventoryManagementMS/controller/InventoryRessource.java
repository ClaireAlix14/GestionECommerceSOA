package fr.insa.inventoryManagementMS.controller;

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

import fr.insa.inventoryManagementMS.model.Product;

@RestController
public class InventoryRessource {
	
	// Simulation de la base de données des stocks
	private static Map<Integer, Product> stocksDB = new HashMap<>();
	
	// Initialisation de la base de données
	static {
        stocksDB.put(101, new Product(101, "Livre", 15, 10.20f));
        stocksDB.put(102, new Product(102, "Film", 2, 20.99f));
        stocksDB.put(105, new Product(105, "BD", 0, 25.00f));
    }
	
	// Lister tous les produits en stock
	@GetMapping(value = "/stocks", produces = MediaType.APPLICATION_JSON_VALUE)
    public List<Product> getAllProducts() {
        return new ArrayList<>(stocksDB.values());
    }
	
	// Récupérer un produit par son id
	@GetMapping(value = "/stocks/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Product getProduct(@PathVariable int id) {
        Product product = stocksDB.get(id);
        return product;
    }
	
	// Vérifier si le stock est suffisant
	@GetMapping(value = "/stocks/{id}/available/{quantity}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Boolean isStockAvailable(@PathVariable int id, @PathVariable int quantity) {
        Product product = stocksDB.get(id);
        if (product == null) {
            return false;
        }
        return (product.getQuantity() >= quantity);
    }
	
	// Ajouter un nouvel article
	@PostMapping(value = "/stocks", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Product addProduct(@RequestBody Product newProduct) {
        stocksDB.put(newProduct.getId(), newProduct);
        return newProduct;
    }
	
	// Mettre à jour un article (ajouter du stock)
	@PutMapping(value = "/stocks/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Product updateProduct(@PathVariable int id, @RequestBody Product updatedProduct) {
        updatedProduct.setId(id);
        stocksDB.put(id, updatedProduct);
        return updatedProduct;
    }
	
	// (update le stock avec juste un paramètre d'url)
	@PutMapping(value = "/stocks/{id}/{num}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Product updateProductStock(@PathVariable int id, @PathVariable int num) {
		Product product = stocksDB.get(id);
		product.setQuantity(product.getQuantity() + num);
        return product;
    }
	
	// Décrémenter le stock après une commande
	@PutMapping(value = "/stocks/{id}/decrease/{quantity}")
    public Product decreaseStock(@PathVariable int id, @PathVariable int quantity) {
        Product product = stocksDB.get(id);
        product.setQuantity(product.getQuantity() - quantity);
        return product;
    }
	
	// Supprimer un article du stock
	@DeleteMapping(value = "/stocks/{id}")
    public void deleteProduct(@PathVariable int id) {
        stocksDB.remove(id);
    }
}
