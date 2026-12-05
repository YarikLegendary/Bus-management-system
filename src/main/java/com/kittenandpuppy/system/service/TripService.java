package com.kittenandpuppy.system.service;

import com.kittenandpuppy.system.entity.Trip;
import com.kittenandpuppy.system.entity.TripStatus;

import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;

public interface TripService {
    List<Trip> findAll();
    Optional<Trip> findById(Long id);
    Trip save(Trip trip);
    void deleteById(Long id);
    List<Trip> findByBusId(Long busId);
    List<Trip> findByDriverId(Long driverId);
    List<Trip> findByStatus(TripStatus status);
    List<Trip> findByDriverIdAndStatus(Long driverId, TripStatus status);
    List<Trip> findDelayedTrips();
    List<Trip> findByPeriod(LocalDateTime from, LocalDateTime to);
}
