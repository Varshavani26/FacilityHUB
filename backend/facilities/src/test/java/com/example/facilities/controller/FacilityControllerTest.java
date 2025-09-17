package com.example.facilities.controller;

import com.example.facilities.model.Facility;
import com.example.facilities.model.User;
import com.example.facilities.service.FacilityService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FacilityController.class)
class FacilityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FacilityService facilityService;

    private Facility facility;
    private User admin;

    @BeforeEach
    void setUp() {
        admin = new User(1L, "admin", "password", "ADMIN", "1234567890");
        facility = new Facility(1L, "Gym", "Fitness center", true, admin);
    }

    @Test
    void testCreateFacility() throws Exception {
        when(facilityService.createFacility(any(Facility.class))).thenReturn(facility);

        mockMvc.perform(post("/api/facilities/create")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Gym\",\"description\":\"Fitness center\",\"available\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Gym"));
    }

    @Test
    void testGetAllFacilities() throws Exception {
        when(facilityService.getAllFacilities()).thenReturn(List.of(facility));

        mockMvc.perform(get("/api/facilities/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Gym"));
    }

    @Test
    void testGetFacilityById() throws Exception {
        when(facilityService.getFacilityById(1L)).thenReturn(facility);

        mockMvc.perform(get("/api/facilities/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Gym"))
                .andExpect(jsonPath("$.createdBy.contactNumber").value("1234567890"));
    }

    @Test
    void testUpdateFacility() throws Exception {
        when(facilityService.updateFacility(eq(1L), any(Facility.class))).thenReturn(facility);

        mockMvc.perform(put("/api/facilities/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\":\"Updated Gym\",\"description\":\"Updated center\",\"available\":false}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Gym"));
    }

    @Test
    void testDeleteFacility() throws Exception {
        mockMvc.perform(delete("/api/facilities/1"))
                .andExpect(status().isNoContent());
    }
}

