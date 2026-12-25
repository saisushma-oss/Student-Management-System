package com.example.demo.serviceimplementation;

import java.util.List;

import java.util.Optional;



import com.example.demo.repository.registrationrepository;
import com.example.demo.service.registrationservice;

public class registrationserviceimple implements registrationservice {
	final registrationrepository repo;

	registrationserviceimple(registrationrepository repo) {
		this.repo = repo;
	}

	@Override
	public String registration(com.example.demo.models.registration r) {
		repo.save(r);
		return "Successfully inserted";
	}

	@Override
	public String registrations(List<com.example.demo.models.registration> re) {
		repo.saveAll(re);
		return "Successfully inserted";
	}

	@Override
	public String deletebyid(Integer id) {
		repo.deleteById(id);
		return "Successfully deleted:"+id;
	}

	@Override
	public String deletebyemail(String email) {
		repo.deleteByEmail(email);
		return "Successfully deleted:"+email;
	}

	@Override
	public String deletebymobilenumber(long mobilenumber) {
		repo.deleteByMobilenumber(mobilenumber);
		return "Successfully deleted:"+mobilenumber;
	}

	@Override
	public String deletebyusername(String username) {
		repo.deleteByUsername(username);
		return "Successfully deleted:"+username;
	}

	@Override
	public Optional<com.example.demo.models.registration> registrationdatabyid(Integer id) {
		return repo.findById(id);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyemail(String email) {
		return repo.findByEmail(email);
	}

	@Override
	public com.example.demo.models.registration registrationdatabymobilenumber(long mobilenumber) {
			return repo.findByMobilenumber(mobilenumber);
	}

	@Override
	public com.example.demo.models.registration registrationdatabyusername(String username) {
		return repo.findByUsername(username);
	}

	@Override
	public List<com.example.demo.models.registration> getalldetails() {
		return repo.findAll();
	}
}
