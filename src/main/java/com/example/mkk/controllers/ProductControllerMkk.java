package com.example.mkk.controllers;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.mkk.model.ProductMkk;
import com.example.mkk.service.ProductServiceMkk;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/products")
public class ProductControllerMkk {
	
	private ProductServiceMkk productServiceMkk;

	public ProductControllerMkk(ProductServiceMkk productServiceMkk) {
		super();
		this.productServiceMkk = productServiceMkk;
	}
	
	@GetMapping("/list")
	public ResponseEntity<?> getAllProductsList(@RequestParam Optional<Long> userId) {
	    List<ProductMkk> products = productServiceMkk.getAllProducts(userId);
	    return ResponseEntity.ok(Map.of(
	        "success", true,
	        "data", products
	    ));
	}
	
	@PostMapping(value = "/add", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> createOneProduct(
	    @RequestParam("userId") Long userId,
	    @RequestParam("name") String name,
	    @RequestParam("description") String description,
	    @RequestParam("price") double price,
	    @RequestParam("category") String category,
	    
	    @RequestParam(value = "image", required = false) MultipartFile imageFile,
	    @RequestParam("stock") double stock,
	    @RequestParam("location") String location,
	    @RequestParam("deliveryTime") String deliveryTime,
	    @RequestParam("discountPercentage") int discountPercentage,
	    @RequestParam("packagingType") String packagingType,
	    @RequestParam("unit") String unit,
	    @RequestParam("harvestDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate harvestDate
	) {
	    ProductMkk saved = productServiceMkk.createOneProduct(userId, name, description, price, category, imageFile, stock, location,
	            deliveryTime, discountPercentage, packagingType, unit, harvestDate);
	    if (saved != null) {
	        return ResponseEntity.ok().body(Map.of(
	            "success", true,
	            "message", "Product successfully added!",
	            "product", saved
	        ));
	    } else {
	        return ResponseEntity.status(400).body(Map.of(
	            "success", false,
	            "message", "Failed to add product"
	        ));
	    }
	}
	
	@GetMapping("/images/{productId}")
	public ResponseEntity<byte[]> getProductImage(@PathVariable Long productId) {
	    ProductMkk product = productServiceMkk.getOneProductById(productId);
	    if (product == null || product.getImage() == null) {
	        return ResponseEntity.notFound().build();
	    }
	    return ResponseEntity.ok()
	            .contentType(MediaType.IMAGE_PNG)
	            .body(product.getImage());
	}
	
	@GetMapping("/{productId}")
	public ResponseEntity<?> getOneProduct(@PathVariable Long productId) {
	    ProductMkk product = productServiceMkk.getOneProductById(productId);
	    if (product == null) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	            .body(Map.of("success", false, "message", "Product not found"));
	    }
	    return ResponseEntity.ok(Map.of(
	        "success", true,
	        "data", product
	    ));
	}
	
	@PutMapping(value = "/update/{productId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> updateOneProduct(
	        @PathVariable Long productId,
	        @RequestParam(value = "name", required = false) String name,
	        @RequestParam(value = "description", required = false) String description,
	        @RequestParam(value = "price", required = false) Double price,
	        @RequestParam(value = "category", required = false) String category,
	        @RequestParam(value = "image", required = false) MultipartFile imageFile,
	        @RequestParam(value = "stock", required = false) Double stock,
	        @RequestParam(value = "location", required = false) String location,
	        @RequestParam(value = "deliveryTime", required = false) String deliveryTime,
	        @RequestParam(value = "discountPercentage", required = false) Integer discountPercentage,
	        @RequestParam(value = "packagingType", required = false) String packagingType,
	        @RequestParam(value = "unit", required = false) String unit,
	        @RequestParam(value = "harvestDate", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate harvestDate
	) {
	    try {
	        ProductMkk updated = productServiceMkk.updateOneProductById(
	                productId, name, description, price, category,
	                imageFile, stock, location, deliveryTime,
	                discountPercentage, packagingType, unit, harvestDate
	        );
	        return ResponseEntity.ok(Map.of(
	                "success", true,
	                "message", "Product updated successfully",
	                "product", updated
	        ));
	    } catch (RuntimeException e) {
	        return ResponseEntity.status(404).body(Map.of(
	                "success", false,
	                "message", e.getMessage()
	        ));
	    }
	}
	
	@DeleteMapping("/{productId}")
	public ResponseEntity<?> deleteOneProduct(@PathVariable Long productId) {
	    productServiceMkk.deleteOneProductById(productId);
	    return ResponseEntity.ok(Map.of(
	        "success", true,
	        "message", "Product successfully deleted"
	    ));
	}
	
}
