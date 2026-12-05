package com.kittenandpuppy.system.controller;

import com.kittenandpuppy.system.dto.BusDTO;
import com.kittenandpuppy.system.dto.CreateBusDTO;
import com.kittenandpuppy.system.dto.CreateDriverDTO;
import com.kittenandpuppy.system.dto.DriverDTO;
import com.kittenandpuppy.system.entity.Bus;
import com.kittenandpuppy.system.entity.BusStatus;
import com.kittenandpuppy.system.entity.Driver;
import com.kittenandpuppy.system.service.DriverService;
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
@RequestMapping("/api/drivers")
public class DriverController {

    @Autowired
    private DriverService driverService;

    @GetMapping("/{id}")
    public ResponseEntity<DriverDTO> getDriverById(@PathVariable Long id) {
        Optional<Driver> driver = driverService.findById(id);
        if(driver.isPresent()){
            return ResponseEntity.ok(convertToDTO(driver.get()));
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/license/{licenseNumber}")
    public ResponseEntity<DriverDTO> getDriverByLicense(@PathVariable String licenseNumber) {
        Optional<Driver> driver = driverService.findByLicenseNumber(licenseNumber);
        if(driver.isPresent()){
            return ResponseEntity.ok(convertToDTO(driver.get()));
        } else{
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<DriverDTO> createDriver(@Valid @RequestBody CreateDriverDTO dto) {
        try {
            Driver driver = new Driver();
            fillEntity(driver, dto);
            Driver saved = driverService.save(driver);
            return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(saved));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<DriverDTO> updateDriver(@PathVariable Long id,
                                            @Valid @RequestBody CreateDriverDTO dto) {
        Optional<Driver> existing = driverService.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        try {
            Driver driver = existing.get();
            fillEntity(driver, dto);
            return ResponseEntity.ok(convertToDTO(driverService.save(driver)));
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDriver(@PathVariable Long id) {
        if (driverService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        try {
            driverService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (DataIntegrityViolationException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }

    private void fillEntity(Driver driver, CreateDriverDTO dto) {
        driver.setName(dto.getName());
        driver.setLicenseNumber(dto.getLicenseNumber());
        driver.setPhone(dto.getPhone());
    }

    private DriverDTO convertToDTO(Driver driver) {
        return new DriverDTO(driver.getId(), driver.getName(),
                driver.getLicenseNumber(), driver.getPhone());
    }
}
