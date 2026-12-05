package com.kittenandpuppy.system.controller;

import com.kittenandpuppy.system.dto.BusDTO;
import com.kittenandpuppy.system.dto.CreateBusDTO;
import com.kittenandpuppy.system.entity.Bus;
import com.kittenandpuppy.system.entity.BusStatus;
import com.kittenandpuppy.system.service.BusService;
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
@RequestMapping("/api/buses")
public class BusController {

    @Autowired
    private BusService busService;

    @GetMapping
    public ResponseEntity<List<BusDTO>> getAllBuses() {
        List<BusDTO> result = busService.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BusDTO> getBusById(@PathVariable Long id) {
        Optional<Bus> bus = busService.findById(id);
        if(bus.isPresent()){
            return ResponseEntity.ok(convertToDTO(bus.get()));
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/plate/{plateNumber}")
    public ResponseEntity<BusDTO> getBusByPlate(@PathVariable String plateNumber) {
        Optional<Bus> bus = busService.findByPlateNumber(plateNumber);
        if(bus.isPresent()){
            return ResponseEntity.ok(convertToDTO(bus.get()));
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<BusDTO>> getBusesByStatus(@PathVariable BusStatus status) {
        List<BusDTO> result = busService.findByStatus(status).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @PostMapping
    public ResponseEntity<BusDTO> createBus(@Valid @RequestBody CreateBusDTO dto) {
        try {
            Bus bus = new Bus();
            fillEntity(bus, dto);
            if (bus.getStatus() == null) {
                bus.setStatus(BusStatus.ACTIVE);
            }
            Bus saved = busService.save(bus);
            return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(saved));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<BusDTO> updateBus(@PathVariable Long id,
                                            @Valid @RequestBody CreateBusDTO dto) {
        Optional<Bus> existing = busService.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        try {
            Bus bus = existing.get();
            fillEntity(bus, dto);
            return ResponseEntity.ok(convertToDTO(busService.save(bus)));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBus(@PathVariable Long id) {
        if (busService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        try {
            busService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    private void fillEntity(Bus bus, CreateBusDTO dto) {
        bus.setPlateNumber(dto.getPlateNumber());
        bus.setModel(dto.getModel());
        bus.setCapacity(dto.getCapacity());
        bus.setManufactureYear(dto.getManufactureYear());
        if (dto.getStatus() != null) {
            bus.setStatus(dto.getStatus());
        }
    }

    private BusDTO convertToDTO(Bus bus) {
        return new BusDTO(bus.getId(), bus.getPlateNumber(), bus.getModel(),
                bus.getCapacity(), bus.getManufactureYear(), bus.getStatus());
    }
}
