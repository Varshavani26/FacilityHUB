
package com.example.facilities.service;

import com.example.facilities.model.Facility;
import com.example.facilities.model.User;
import com.example.facilities.repository.FacilityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FacilityServiceTest {

    @Mock
    private FacilityRepository facilityRepository;

    @Mock
    private UserService userService;

    @InjectMocks
    private FacilityService facilityService;

    private User admin;
    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        admin = new User(1L, "admin", "password", "ADMIN", "1234567890");
        user = new User(2L, "user", "password", "USER", "0987654321");
    }

    @Test
    void testCreateFacilityAsAdmin() {
        Facility facility = new Facility(null, "Gym", "Fitness center", true, null);
        when(userService.getCurrentUser()).thenReturn(admin);
        when(facilityRepository.save(any(Facility.class))).thenReturn(facility);

        Facility result = facilityService.createFacility(facility);

        assertNotNull(result);
        assertEquals("Gym", result.getName());
        assertEquals(admin, result.getCreatedBy());
        verify(facilityRepository).save(facility);
    }

    @Test
    void testCreateFacilityAsUser() {
        Facility facility = new Facility(null, "Gym", "Fitness center", true, null);
        when(userService.getCurrentUser()).thenReturn(user);

        assertThrows(IllegalArgumentException.class, () -> facilityService.createFacility(facility));
    }

    @Test
    void testGetAllFacilitiesAsAdmin() {
        when(userService.getCurrentUser()).thenReturn(admin);
        when(facilityRepository.findByCreatedBy(admin)).thenReturn(List.of(new Facility(1L, "Gym", "Fitness center", true, admin)));

        List< Facility> facilities = facilityService.getAllFacilities();

        assertEquals(1, facilities.size());
        assertEquals("Gym", facilities.get(0).getName());
    }

    @Test
    void testGetAllFacilitiesAsUser() {
        when(userService.getCurrentUser()).thenReturn(user);
        when(facilityRepository.findAll()).thenReturn(List.of(new Facility(1L, "Gym", "Fitness center", true, admin)));

        List<Facility> facilities = facilityService.getAllFacilities();

        assertEquals(1, facilities.size());
        assertEquals("Gym", facilities.get(0).getName());
    }

    @Test
    void testUpdateFacilityAuthorized() {
        Facility existing = new Facility(1L, "Gym", "Fitness center", true, admin);
        Facility update = new Facility(null, "Updated Gym", "Updated center", false, null);
        when(userService.getCurrentUser()).thenReturn(admin);
        when(facilityRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(facilityRepository.save(any(Facility.class))).thenReturn(existing);

        Facility result = facilityService.updateFacility(1L, update);

        assertNotNull(result);
        assertEquals("Updated Gym", result.getName());
    }

    @Test
    void testUpdateFacilityUnauthorized() {
        Facility existing = new Facility(1L, "Gym", "Fitness center", true, admin);
        when(userService.getCurrentUser()).thenReturn(user);
        when(facilityRepository.findById(1L)).thenReturn(Optional.of(existing));

        assertThrows(IllegalArgumentException.class, () -> facilityService.updateFacility(1L, existing));
    }

    @Test
    void testDeleteFacilityAuthorized() {
        Facility existing = new Facility(1L, "Gym", "Fitness center", true, admin);
        when(userService.getCurrentUser()).thenReturn(admin);
        when(facilityRepository.findById(1L)).thenReturn(Optional.of(existing));

        facilityService.deleteFacility(1L);

        verify(facilityRepository).deleteById(1L);
    }

    @Test
    void testGetFacilityById() {
        Facility facility = new Facility(1L, "Gym", "Fitness center", true, admin);
        when(userService.getCurrentUser()).thenReturn(user);
        when(facilityRepository.findById(1L)).thenReturn(Optional.of(facility));

        Facility result = facilityService.getFacilityById(1L);

        assertNotNull(result);
        assertEquals("Gym", result.getName());
        assertEquals("1234567890", result.getCreatedBy().getContactNumber());
    }
}