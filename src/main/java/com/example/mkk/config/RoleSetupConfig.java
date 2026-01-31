package com.example.mkk.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.mkk.model.RoleMkk;
import com.example.mkk.repositories.RoleRepositoryMkk;

@Configuration
public class RoleSetupConfig {

	@Bean
    CommandLineRunner setupDefaultRoles(RoleRepositoryMkk roleRepository) {
        return args -> {
            if (roleRepository.findByName("FARMER") == null)
                roleRepository.save(new RoleMkk("FARMER"));

            if (roleRepository.findByName("USER") == null)
                roleRepository.save(new RoleMkk("USER"));
        };
    }
}
