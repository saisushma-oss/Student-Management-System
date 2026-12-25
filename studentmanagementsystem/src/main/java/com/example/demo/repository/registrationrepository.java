package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.models.registration;

public interface registrationrepository extends JpaRepository<registration, Integer> {
	void deleteByEmail(String email);
	void deleteByMobilenumber(long mobilenumber);
	void deleteByUsername(String username);
	registration findByEmail(String username);
	registration findByMobilenumber(long mobilenumber);
	registration findByUsername(String username);
	

}
