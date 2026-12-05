package com.kittenandpuppy.system.service.impl;

import com.kittenandpuppy.system.entity.Trip;
import com.kittenandpuppy.system.entity.TripStatus;
import com.kittenandpuppy.system.repository.TripRepository;
import com.kittenandpuppy.system.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TripServiceImpl implements TripService {

    @Autowired
    private TripRepository tripRepository;

    @Override
    public List<Trip> findAll() {
        return tripRepository.findAll();
    }

    @Override
    public Optional<Trip> findById(Long id) {
        return tripRepository.findById(id);
    }

    @Override
    public Trip save(Trip trip) {
        return tripRepository.save(trip);
    }

    @Override
    public void deleteById(Long id) {
        tripRepository.deleteById(id);
    }

    @Override
    public List<Trip> findByBusId(Long busId) {
        return tripRepository.findByBusId(busId);
    }

    @Override
    public List<Trip> findByDriverId(Long driverId) {
        return tripRepository.findByDriverId(driverId);
    }

    @Override
    public List<Trip> findByStatus(TripStatus status) {
        return tripRepository.findByStatus(status);
    }

    @Override
    public List<Trip> findByDriverIdAndStatus(Long driverId, TripStatus status) {
        return tripRepository.findByDriverIdAndStatus(driverId, status);
    }

    @Override
    public List<Trip> findDelayedTrips() {
        return tripRepository.findDelayedTrips(LocalDateTime.now());
    }

    @Override
    public List<Trip> findByPeriod(LocalDateTime from, LocalDateTime to) {
        return tripRepository.findByDepartureTimeBetween(from, to);
    }
}