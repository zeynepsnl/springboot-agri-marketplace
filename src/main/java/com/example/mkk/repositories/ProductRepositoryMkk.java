package com.example.mkk.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mkk.model.ProductMkk;
import com.example.mkk.model.UserMkk;

public interface ProductRepositoryMkk extends JpaRepository<ProductMkk, Long> {

	List<ProductMkk> findByUser(UserMkk user);
	List<ProductMkk> findByUserId(Long userId);
}
