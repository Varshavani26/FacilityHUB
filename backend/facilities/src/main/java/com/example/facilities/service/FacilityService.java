package com.example.facilities.service;

import com.example.facilities.model.Facility;
import com.example.facilities.model.User;
import com.example.facilities.repository.FacilityRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@Validated
public class FacilityService {

    private final FacilityRepository facilityRepository;
    private final UserService userService;

    public FacilityService(FacilityRepository facilityRepository, UserService userService) {
        this.facilityRepository = facilityRepository;
        this.userService = userService;
    }

    public Facility createFacility(@Valid Facility facility) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null || !"ADMIN".equals(currentUser.getRole())) {
            throw new IllegalArgumentException("Only logged-in admins can create facilities");
        }
        facility.setCreatedBy(currentUser);
        return facilityRepository.save(facility);
    }

    public List<Facility> getAllFacilities() {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            throw new IllegalArgumentException("User not logged in");
        }
        if ("ADMIN".equals(currentUser.getRole())) {
            return facilityRepository.findByCreatedBy(currentUser);
        } else {
            return facilityRepository.findAll();
        }
    }

    public Facility updateFacility(Long id, @Valid Facility facility) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            throw new IllegalArgumentException("User not logged in");
        }
        Facility existing = facilityRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Facility not found"));
        if (!"ADMIN".equals(currentUser.getRole()) || !existing.getCreatedBy().getId().equals(currentUser.getId())) {
            throw new IllegalArgumentException("Not authorized to update this facility");
        }
        existing.setName(facility.getName());
        existing.setDescription(facility.getDescription());
        existing.setAvailable(facility.isAvailable());
        return facilityRepository.save(existing);
    }

    public void deleteFacility(Long id) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            throw new IllegalArgumentException("User not logged in");
        }
        Facility existing = facilityRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Facility not found"));
        if (!"ADMIN".equals(currentUser.getRole()) || !existing.getCreatedBy().getId().equals(currentUser.getId())) {
            throw new IllegalArgumentException("Not authorized to delete this facility");
        }
        facilityRepository.deleteById(id);
    }

    public Facility getFacilityById(Long id) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            throw new IllegalArgumentException("User not logged in");
        }
        return facilityRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Facility not found"));
    }
}

