package com.example.mkk.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.mkk.model.RoleMkk;


@Repository
public interface RoleRepositoryMkk extends JpaRepository<RoleMkk, Integer> {
	RoleMkk findByName(String name);
}
