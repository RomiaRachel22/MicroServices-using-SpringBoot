package com.server.product_service.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.product_service.entity.Product;
import com.server.product_service.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {
	@Autowired
	private ProductRepository ProductRepository;
	
	//create a product
	@PostMapping
	public Product addProduct(@RequestBody Product product) {
		return ProductRepository.save(product);
	}
	
	//get all products
	@GetMapping
	public List<Product> getAllProducts(){
		return ProductRepository.findAll();
	}
	
	//get product by id
	
	@GetMapping("/{productId}")
	public ResponseEntity<Product> getProductByID(@PathVariable Long productId){
		Product product = ProductRepository.findById(productId).orElseThrow(()->new RuntimeException("Product not found with ID"+productId));
		return ResponseEntity.ok(product);
	}
	@DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        if (ProductRepository.existsById(id)) {
            ProductRepository.deleteById(id);
            return "Product with id " + id + " deleted successfully!";
        } else {
            return "Product with id " + id + " not found!";
        }
    }
}
