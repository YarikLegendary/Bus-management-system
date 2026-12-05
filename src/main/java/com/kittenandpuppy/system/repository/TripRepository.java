package com.kittenandpuppy.system.repository;

import com.kittenandpuppy.system.entity.Trip;
import com.kittenandpuppy.system.entity.TripStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByBusId(Long busId);

    List<Trip> findByDriverId(Long driverId);

    List<Trip> findByRouteId(Long routeId);

    List<Trip> findByStatus(TripStatus status);

    List<Trip> findByDriverIdAndStatus(Long driverId, TripStatus status);

    List<Trip> findByDepartureTimeBetween(LocalDateTime from, LocalDateTime to);

    @Query("SELECT t FROM Trip t WHERE t.departureTime < :now AND t.status = 'SCHEDULED'")
    List<Trip> findDelayedTrips(@Param("now") LocalDateTime now);
}