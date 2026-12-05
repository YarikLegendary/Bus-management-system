package com.kittenandpuppy.system.service;

import com.kittenandpuppy.system.entity.Bus;
import com.kittenandpuppy.system.entity.BusStatus;
import com.kittenandpuppy.system.repository.BusRepository;
import com.kittenandpuppy.system.service.impl.BusServiceImpl;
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
class BusServiceTest {

    @Mock
    private BusRepository busRepository;

    @InjectMocks
    private BusServiceImpl busService;

    private Bus testBus;

    @BeforeEach
    void setUp() {
        testBus = new Bus("А123ВС77", "ЛиАЗ-5292", 110, 2019);
        testBus.setId(1L);
    }

    @Test
    void findAll_ShouldReturnAllBuses() {
        when(busRepository.findAll()).thenReturn(List.of(testBus));

        List<Bus> result = busService.findAll();

        assertEquals(1, result.size());
        assertEquals("А123ВС77", result.get(0).getPlateNumber());
        verify(busRepository).findAll();
    }

    @Test
    void findById_WhenBusExists_ShouldReturnBus() {
        when(busRepository.findById(1L)).thenReturn(Optional.of(testBus));

        Optional<Bus> result = busService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("ЛиАЗ-5292", result.get().getModel());
        verify(busRepository).findById(1L);
    }

    @Test
    void findById_WhenBusNotExists_ShouldReturnEmpty() {
        when(busRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Bus> result = busService.findById(999L);

        assertFalse(result.isPresent());
        verify(busRepository).findById(999L);
    }

    @Test
    void save_ShouldReturnSavedBus() {
        when(busRepository.save(any(Bus.class))).thenReturn(testBus);

        Bus result = busService.save(testBus);

        assertEquals("А123ВС77", result.getPlateNumber());
        verify(busRepository).save(testBus);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        doNothing().when(busRepository).deleteById(1L);

        busService.deleteById(1L);

        verify(busRepository).deleteById(1L);
    }

    @Test
    void findByPlateNumber_ShouldReturnBus() {
        when(busRepository.findByPlateNumber("А123ВС77")).thenReturn(Optional.of(testBus));

        Optional<Bus> result = busService.findByPlateNumber("А123ВС77");

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
        verify(busRepository).findByPlateNumber("А123ВС77");
    }

    @Test
    void findByStatus_ShouldReturnBusesWithStatus() {
        when(busRepository.findByStatus(BusStatus.ACTIVE)).thenReturn(List.of(testBus));

        List<Bus> result = busService.findByStatus(BusStatus.ACTIVE);

        assertEquals(1, result.size());
        assertEquals(BusStatus.ACTIVE, result.get(0).getStatus());
        verify(busRepository).findByStatus(BusStatus.ACTIVE);
    }
}