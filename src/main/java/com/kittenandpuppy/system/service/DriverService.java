package com.kittenandpuppy.system.service;
import com.kittenandpuppy.system.entity.Driver;

import java.util.List;
import java.util.Optional;

public interface DriverService {
    List<Driver> findAll();
    Optional<Driver> findById(Long id);
    Driver save(Driver driver);
    void deleteById(Long id);
    Optional<Driver> findByLicenseNumber(String licenseNumber);
}
