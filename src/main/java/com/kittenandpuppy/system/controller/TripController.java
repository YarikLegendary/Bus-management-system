package com.kittenandpuppy.system.controller;

import com.kittenandpuppy.system.dto.CreateTripDTO;
import com.kittenandpuppy.system.dto.TripDTO;
import com.kittenandpuppy.system.entity.*;
import com.kittenandpuppy.system.service.BusService;
import com.kittenandpuppy.system.service.DriverService;
import com.kittenandpuppy.system.service.RouteService;
import com.kittenandpuppy.system.service.TripService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    @Autowired
    private TripService tripService;
    @Autowired
    private BusService busService;
    @Autowired
    private DriverService driverService;
    @Autowired
    private RouteService routeService;

    @GetMapping
    public ResponseEntity<List<TripDTO>> getAllTrips() {
        return ResponseEntity.ok(toDTOList(tripService.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TripDTO> getTripById(@PathVariable Long id) {
        Optional<Trip> trip = tripService.findById(id);
        if(trip.isPresent()){
            return ResponseEntity.ok(convertToDTO(trip.get()));
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/bus/{busId}")
    public ResponseEntity<List<TripDTO>> getTripsByBus(@PathVariable Long busId) {
        List<Trip> trips = tripService.findByBusId(busId);
        return ResponseEntity.ok(toDTOList(trips));
    }

    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<TripDTO>> getTripsByDriver(@PathVariable Long driverId) {
        List<Trip> trips = tripService.findByDriverId(driverId);
        return ResponseEntity.ok(toDTOList(trips));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<TripDTO>> getTripsByStatus(@PathVariable TripStatus status) {
        List<Trip> trips = tripService.findByStatus(status);
        return ResponseEntity.ok(toDTOList(trips));
    }

    @GetMapping("/delayed")
    public ResponseEntity<List<TripDTO>> getDelayedTrips() {
        List<Trip> trips = tripService.findDelayedTrips();
        return ResponseEntity.ok(toDTOList(trips));
    }

    @GetMapping("/period")
    public ResponseEntity<List<TripDTO>> getTripsByPeriod(
            @RequestParam LocalDateTime from,
            @RequestParam LocalDateTime to) {
        return ResponseEntity.ok(toDTOList(tripService.findByPeriod(from, to)));
    }

    @PostMapping
    public ResponseEntity<TripDTO> createTrip(@Valid @RequestBody CreateTripDTO dto) {
        Trip trip = new Trip();
        if (!fillEntity(trip, dto)) {
            return ResponseEntity.badRequest().build();
        }
        trip.setStatus(TripStatus.SCHEDULED);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(tripService.save(trip)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TripDTO> updateTrip(@PathVariable Long id,
                                              @Valid @RequestBody CreateTripDTO dto) {
        Optional<Trip> existing = tripService.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Trip trip = existing.get();
        if (!fillEntity(trip, dto)) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(convertToDTO(tripService.save(trip)));
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<TripDTO> changeStatus(@PathVariable Long id,
                                                @RequestParam TripStatus status) {
        Optional<Trip> existing = tripService.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Trip trip = existing.get();
        trip.setStatus(status);
        return ResponseEntity.ok(convertToDTO(tripService.save(trip)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrip(@PathVariable Long id) {
        if (tripService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        tripService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private boolean fillEntity(Trip trip, CreateTripDTO dto) {
        Optional<Bus> bus = busService.findById(dto.getBusId());
        Optional<Driver> driver = driverService.findById(dto.getDriverId());
        Optional<Route> route = routeService.findById(dto.getRouteId());

        if (bus.isEmpty() || driver.isEmpty() || route.isEmpty()) {
            return false;
        }
        if (bus.get().getStatus() != BusStatus.ACTIVE) {
            return false;
        }
        trip.setBus(bus.get());
        trip.setDriver(driver.get());
        trip.setRoute(route.get());
        trip.setDepartureTime(dto.getDepartureTime());
        trip.setArrivalTime(dto.getArrivalTime());
        return true;
    }

    private TripDTO convertToDTO(Trip trip) {
        TripDTO dto = new TripDTO();
        dto.setId(trip.getId());
        dto.setDepartureTime(trip.getDepartureTime());
        dto.setArrivalTime(trip.getArrivalTime());
        dto.setStatus(trip.getStatus());

        if (trip.getBus() != null) {
            dto.setBusId(trip.getBus().getId());
            dto.setBusPlateNumber(trip.getBus().getPlateNumber());
        }
        if (trip.getDriver() != null) {
            dto.setDriverId(trip.getDriver().getId());
            dto.setDriverName(trip.getDriver().getName());
        }
        if (trip.getRoute() != null) {
            dto.setRouteId(trip.getRoute().getId());
            dto.setRouteNumber(trip.getRoute().getNumber());
            dto.setRouteDescription(trip.getRoute().getStartPoint()
                    + " - " + trip.getRoute().getEndPoint());
        }
        return dto;
    }

    private List<TripDTO> toDTOList(List<Trip> trips) {
        return trips.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

}
