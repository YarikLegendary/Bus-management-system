package com.kittenandpuppy.system.controller;

import com.kittenandpuppy.system.dto.CreateRouteDTO;
import com.kittenandpuppy.system.entity.Route;
import com.kittenandpuppy.system.repository.RouteRepository;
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
class RouteControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private RouteRepository routeRepository;

    @Test
    void createRoute_ShouldReturnCreatedRoute() throws Exception {
        CreateRouteDTO dto = new CreateRouteDTO();
        dto.setNumber("T-900");
        dto.setStartPoint("Точка А");
        dto.setEndPoint("Точка Б");
        dto.setDistance(10.5);

        mockMvc.perform(post("/api/routes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.number").value("T-900"))
                .andExpect(jsonPath("$.endPoint").value("Точка Б"));
    }

    @Test
    void getRouteById_WhenExists_ShouldReturnRoute() throws Exception {
        Route route = routeRepository.save(new Route("T-901", "От", "До"));

        mockMvc.perform(get("/api/routes/{id}", route.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.number").value("T-901"));
    }

    @Test
    void getRouteById_WhenNotExists_ShouldReturnNotFound() throws Exception {
        mockMvc.perform(get("/api/routes/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getRouteByNumber_ShouldReturnRoute() throws Exception {
        routeRepository.save(new Route("T-902", "От", "До"));

        mockMvc.perform(get("/api/routes/number/{number}", "T-902"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.startPoint").value("От"));
    }
}