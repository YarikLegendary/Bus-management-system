package com.kittenandpuppy.system.service;

import com.kittenandpuppy.system.entity.Driver;
import com.kittenandpuppy.system.repository.DriverRepository;
import com.kittenandpuppy.system.service.impl.DriverServiceImpl;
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
class DriverServiceTest {

    @Mock
    private DriverRepository driverRepository;

    @InjectMocks
    private DriverServiceImpl driverService;

    private Driver testDriver;

    @BeforeEach
    void setUp() {
        testDriver = new Driver();
        testDriver.setId(1L);
        testDriver.setName("Иван Петров");
        testDriver.setLicenseNumber("77 01 123456");
        testDriver.setPhone("+7 900 111-22-33");
    }

    @Test
    void findAll_ShouldReturnAllDrivers() {
        when(driverRepository.findAll()).thenReturn(List.of(testDriver));

        List<Driver> result = driverService.findAll();

        assertEquals(1, result.size());
        verify(driverRepository).findAll();
    }

    @Test
    void findById_WhenDriverExists_ShouldReturnDriver() {
        when(driverRepository.findById(1L)).thenReturn(Optional.of(testDriver));

        Optional<Driver> result = driverService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Иван Петров", result.get().getName());
    }

    @Test
    void findById_WhenDriverNotExists_ShouldReturnEmpty() {
        when(driverRepository.findById(999L)).thenReturn(Optional.empty());

        assertFalse(driverService.findById(999L).isPresent());
        verify(driverRepository).findById(999L);
    }

    @Test
    void save_ShouldReturnSavedDriver() {
        when(driverRepository.save(any(Driver.class))).thenReturn(testDriver);

        Driver result = driverService.save(testDriver);

        assertEquals("77 01 123456", result.getLicenseNumber());
        verify(driverRepository).save(testDriver);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        driverService.deleteById(1L);

        verify(driverRepository).deleteById(1L);
    }

    @Test
    void findByLicenseNumber_ShouldReturnDriver() {
        when(driverRepository.findByLicenseNumber("77 01 123456")).thenReturn(Optional.of(testDriver));

        Optional<Driver> result = driverService.findByLicenseNumber("77 01 123456");

        assertTrue(result.isPresent());
        verify(driverRepository).findByLicenseNumber("77 01 123456");
    }
}