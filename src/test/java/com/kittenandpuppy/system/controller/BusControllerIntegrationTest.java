package com.kittenandpuppy.system.controller;

import com.kittenandpuppy.system.dto.CreateBusDTO;
import com.kittenandpuppy.system.entity.Bus;
import com.kittenandpuppy.system.repository.BusRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
@WithMockUser(roles = "USER")
class BusControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private BusRepository busRepository;

    @Test
    void getAllBuses_ShouldReturnArray() throws Exception {
        mockMvc.perform(get("/api/buses"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void createBus_ShouldReturnCreatedBus() throws Exception {
        CreateBusDTO dto = new CreateBusDTO();
        dto.setPlateNumber("TEST001");
        dto.setModel("Тестовая модель");
        dto.setCapacity(50);
        dto.setManufactureYear(2024);

        mockMvc.perform(post("/api/buses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.plateNumber").value("TEST001"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void createBus_WithInvalidData_ShouldReturnBadRequest() throws Exception {
        CreateBusDTO dto = new CreateBusDTO();
        dto.setPlateNumber("");
        dto.setModel("Модель");
        dto.setCapacity(-5);

        mockMvc.perform(post("/api/buses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getBusById_WhenBusExists_ShouldReturnBus() throws Exception {
        Bus bus = busRepository.save(new Bus("TEST002", "Модель", 40, 2020));

        mockMvc.perform(get("/api/buses/{id}", bus.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bus.getId()))
                .andExpect(jsonPath("$.plateNumber").value("TEST002"));
    }

    @Test
    void getBusById_WhenBusNotExists_ShouldReturnNotFound() throws Exception {
        mockMvc.perform(get("/api/buses/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteBus_ShouldReturnNoContent() throws Exception {
        Bus bus = busRepository.save(new Bus("TEST003", "Модель", 40, 2020));

        mockMvc.perform(delete("/api/buses/{id}", bus.getId()))
                .andExpect(status().isNoContent());
    }

    @Test
    void getBuses_WithoutAuthentication_ShouldReturnUnauthorized() throws Exception {
        mockMvc.perform(get("/api/buses").with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.anonymous()))
                .andExpect(status().isUnauthorized());
    }
}