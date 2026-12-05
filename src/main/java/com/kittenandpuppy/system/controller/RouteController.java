package com.kittenandpuppy.system.controller;

import com.kittenandpuppy.system.dto.BusDTO;
import com.kittenandpuppy.system.dto.CreateBusDTO;
import com.kittenandpuppy.system.dto.CreateRouteDTO;
import com.kittenandpuppy.system.dto.RouteDTO;
import com.kittenandpuppy.system.entity.Bus;
import com.kittenandpuppy.system.entity.BusStatus;
import com.kittenandpuppy.system.entity.Route;
import com.kittenandpuppy.system.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    @GetMapping
    public ResponseEntity<List<RouteDTO>> getAllRoutes() {
        List<RouteDTO> result = routeService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RouteDTO> getRouteById(@PathVariable Long id) {
        Optional<Route> route = routeService.findById(id);
        if(route.isPresent()){
            return ResponseEntity.ok(convertToDTO(route.get()));
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/number/{number}")
    public ResponseEntity<RouteDTO> getRouteByNumber(@PathVariable String number) {
        Optional<Route> route = routeService.findByNumber(number);
        if(route.isPresent()){
            return ResponseEntity.ok(convertToDTO(route.get()));
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<RouteDTO> createRoute(@Valid @RequestBody CreateRouteDTO dto) {
        try {
            Route route = new Route();
            fillEntity(route, dto);
            Route saved = routeService.save(route);
            return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(saved));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<RouteDTO> updateRoute(@PathVariable Long id,
                                                @Valid @RequestBody CreateRouteDTO dto) {
        Optional<Route> existing = routeService.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        try {
            Route route = existing.get();
            fillEntity(route, dto);
            return ResponseEntity.ok(convertToDTO(routeService.save(route)));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoute(@PathVariable Long id) {
        if (routeService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        try {
            routeService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    private void fillEntity(Route route, CreateRouteDTO dto) {
        route.setNumber(dto.getNumber());
        route.setStartPoint(dto.getStartPoint());
        route.setEndPoint(dto.getEndPoint());
        route.setDistance(dto.getDistance());
    }

    private RouteDTO convertToDTO(Route route) {
        return new RouteDTO(route.getId(), route.getNumber(), route.getStartPoint(),
                route.getEndPoint(), route.getDistance());
    }
}
