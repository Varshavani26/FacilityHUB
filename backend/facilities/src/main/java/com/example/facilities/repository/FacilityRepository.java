package com.example.facilities.repository;

import java.util.List; 

import org.springframework.data.jpa.repository.JpaRepository; 

import com.example.facilities.model.Facility;
import com.example.facilities.model.User;


public interface FacilityRepository extends JpaRepository<Facility,Long> {
	List<Facility> findByCreatedBy(User createdBy);
}
