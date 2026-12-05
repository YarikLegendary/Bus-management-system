package com.kittenandpuppy.system.service;

import com.kittenandpuppy.system.entity.*;
import com.kittenandpuppy.system.repository.TripRepository;
import com.kittenandpuppy.system.service.impl.TripServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TripServiceTest {

    @Mock
    private TripRepository tripRepository;

    @InjectMocks
    private TripServiceImpl tripService;

    private Trip testTrip;

    @BeforeEach
    void setUp() {
        testTrip = new Trip();
        testTrip.setId(1L);
        testTrip.setDepartureTime(LocalDateTime.of(2026, 11, 25, 9, 30));
        testTrip.setStatus(TripStatus.SCHEDULED);
    }

    @Test
    void findAll_ShouldReturnAllTrips() {
        when(tripRepository.findAll()).thenReturn(List.of(testTrip));

        List<Trip> result = tripService.findAll();

        assertEquals(1, result.size());
        verify(tripRepository).findAll();
    }

    @Test
    void findById_WhenTripExists_ShouldReturnTrip() {
        when(tripRepository.findById(1L)).thenReturn(Optional.of(testTrip));

        Optional<Trip> result = tripService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(TripStatus.SCHEDULED, result.get().getStatus());
    }

    @Test
    void findById_WhenTripNotExists_ShouldReturnEmpty() {
        when(tripRepository.findById(999L)).thenReturn(Optional.empty());

        assertFalse(tripService.findById(999L).isPresent());
    }

    @Test
    void save_ShouldReturnSavedTrip() {
        when(tripRepository.save(any(Trip.class))).thenReturn(testTrip);

        Trip result = tripService.save(testTrip);

        assertEquals(1L, result.getId());
        verify(tripRepository).save(testTrip);
    }

    @Test
    void deleteById_ShouldCallRepository() {
        tripService.deleteById(1L);

        verify(tripRepository).deleteById(1L);
    }

    @Test
    void findByBusId_ShouldReturnTrips() {
        when(tripRepository.findByBusId(1L)).thenReturn(List.of(testTrip));

        List<Trip> result = tripService.findByBusId(1L);

        assertEquals(1, result.size());
        verify(tripRepository).findByBusId(1L);
    }

    @Test
    void findByDriverId_ShouldReturnTrips() {
        when(tripRepository.findByDriverId(1L)).thenReturn(List.of(testTrip));

        List<Trip> result = tripService.findByDriverId(1L);

        assertEquals(1, result.size());
        verify(tripRepository).findByDriverId(1L);
    }

    @Test
    void findByStatus_ShouldReturnTrips() {
        when(tripRepository.findByStatus(TripStatus.SCHEDULED)).thenReturn(List.of(testTrip));

        List<Trip> result = tripService.findByStatus(TripStatus.SCHEDULED);

        assertEquals(1, result.size());
        verify(tripRepository).findByStatus(TripStatus.SCHEDULED);
    }

    @Test
    void findDelayedTrips_ShouldUseCurrentTime() {
        when(tripRepository.findDelayedTrips(any(LocalDateTime.class))).thenReturn(List.of(testTrip));

        List<Trip> result = tripService.findDelayedTrips();

        assertEquals(1, result.size());
        verify(tripRepository).findDelayedTrips(any(LocalDateTime.class));
    }
}