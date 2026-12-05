package com.kittenandpuppy.system.service;

import com.kittenandpuppy.system.entity.Route;
import com.kittenandpuppy.system.repository.RouteRepository;
import com.kittenandpuppy.system.service.impl.RouteServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RouteServiceTest {

    @Mock
    private RouteRepository routeRepository;

    @InjectMocks
    private RouteServiceImpl routeService;

    private Route testRoute;

    @BeforeEach
    void setUp() {
        testRoute = new Route("45", "Центральный вокзал", "Аэропорт");
        testRoute.setId(1L);
        testRoute.setDistance(32.5);
    }

    @Test
    void findAll_ShouldReturnAllRoutes() {
        when(routeRepository.findAll()).thenReturn(List.of(testRoute));

        List<Route> result = routeService.findAll();

        assertEquals(1, result.size());
        assertEquals("45", result.get(0).getNumber());
        verify(routeRepository).findAll();
    }

    @Test
    void findById_WhenRouteExists_ShouldReturnRoute() {
        when(routeRepository.findById(1L)).thenReturn(Optional.of(testRoute));

        Optional<Route> result = routeService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Аэропорт", result.get().getEndPoint());
    }

    @Test
    void findById_WhenRouteNotExists_ShouldReturnEmpty() {
        when(routeRepository.findById(999L)).thenReturn(Optional.empty());

        assertFalse(routeService.findById(999L).isPresent());
    }

    @Test
    void save_ShouldReturnSavedRoute() {
        when(routeRepository.save(any(Route.class))).thenReturn(testRoute);

        Route result = routeService.save(testRoute);

        assertEquals("45", result.getNumber());
        verify(routeRepository).save(testRoute);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        routeService.deleteById(1L);

        verify(routeRepository).deleteById(1L);
    }

    @Test
    void findByNumber_ShouldReturnRoute() {
        when(routeRepository.findByNumber("45")).thenReturn(Optional.of(testRoute));

        Optional<Route> result = routeService.findByNumber("45");

        assertTrue(result.isPresent());
        verify(routeRepository).findByNumber("45");
    }
}