package com.example.mkk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.mkk.model.UserMkk;

//Create(POST), Read(GET), Update(PUT), Delete(DELETE) "CRUD"
@Repository
public interface UserRepositoryMkk extends JpaRepository<UserMkk, Long>{
	UserMkk findByEmail(String email);//find the user with e-mail otherwise null.
	UserMkk findByUsername(String username); //find the user with name.
}
