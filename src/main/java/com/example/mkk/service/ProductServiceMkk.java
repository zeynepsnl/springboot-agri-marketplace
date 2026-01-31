package com.example.mkk.service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.mkk.model.ProductMkk;
import com.example.mkk.model.UserMkk;
import com.example.mkk.repositories.ProductRepositoryMkk;

@Service
public class ProductServiceMkk {
	
	private ProductRepositoryMkk productRepositoryMkk;
    private UserServiceMkk userServiceMkk;
	public ProductServiceMkk(ProductRepositoryMkk productRepositoryMkk, UserServiceMkk userServiceMkk) {
		super();
		this.productRepositoryMkk = productRepositoryMkk;
		this.userServiceMkk = userServiceMkk;
	}

	public List<ProductMkk> getAllProducts(Optional<Long> userId) {
		if(userId.isPresent())
			return productRepositoryMkk.findByUserId(userId.get());
		return productRepositoryMkk.findAll();
	}

	public ProductMkk getOneProductById(Long productId) {
		return productRepositoryMkk.findById(productId).orElse(null);
	}

	public ProductMkk updateOneProductById(Long productId, String name, String description, Double price, String category,
        MultipartFile imageFile, Double stock, String location, String deliveryTime, Integer discountPercentage, String packagingType,
        String unit, LocalDate harvestDate) {

		ProductMkk toUpdate = productRepositoryMkk.findById(productId)
	            .orElseThrow(() -> new RuntimeException("Product not found with id: " + productId));

        if (name != null) toUpdate.setName(name);
        if (description != null) toUpdate.setDescription(description);
        if (price != null) toUpdate.setPrice(price);
        if (category != null) toUpdate.setCategory(category);
        if (stock != null) toUpdate.setStock(stock);
        if (location != null) toUpdate.setLocation(location);
        if (deliveryTime != null) toUpdate.setDeliveryTime(deliveryTime);
        if (discountPercentage != null) toUpdate.setDiscountPercentage(discountPercentage);
        if (packagingType != null) toUpdate.setPackagingType(packagingType);
        if (unit != null) toUpdate.setUnit(unit);
        if (harvestDate != null) toUpdate.setHarvestDate(harvestDate);

        try {
            if (imageFile != null && !imageFile.isEmpty()) {
            toUpdate.setImage(imageFile.getBytes());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return productRepositoryMkk.save(toUpdate);
        }


	public void deleteOneProductById(Long productId) {
		productRepositoryMkk.deleteById(productId);
		
	}

	public ProductMkk createOneProduct(Long userId, String name, String description, double price, String category, 
		MultipartFile imageFile, double stock, String location, String deliveryTime, int discountPercentage,
		String packagingType, String unit, LocalDate harvestDate) {
		System.out.println("UserId from request: " + userId);
	    UserMkk user = userServiceMkk.getOneUser(userId);
	    if (user == null){
	        System.out.println("Kullanıcı bulunamadı! ID: " + userId);
	        throw new RuntimeException("Kullanıcı bulunamadı: ID=" + userId);
	    }

	    ProductMkk toSave = new ProductMkk();
	    toSave.setName(name);
	    toSave.setDescription(description);
	    toSave.setPrice(price);
	    toSave.setCategory(category);
	    toSave.setUser(user);
	    toSave.setStock(stock);
	    toSave.setLocation(location);
	    toSave.setDeliveryTime(deliveryTime);
	    toSave.setDiscountPercentage(discountPercentage);
	    toSave.setPackagingType(packagingType);
	    toSave.setUnit(unit);
	    toSave.setHarvestDate(harvestDate);
	    
	    try {
	        if (imageFile != null && !imageFile.isEmpty()) {
	            toSave.setImage(imageFile.getBytes());
	        }
	    } catch (IOException e) {
	        e.printStackTrace();
	    }

	    return productRepositoryMkk.save(toSave);
	}
	

}
